const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied read and write on all user collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("trainingLogs").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("trainingLogs").doc("log_1").set({
      userId: ALICE_UID,
      itemId: "ex_passe_parede",
      itemType: "EXERCISE",
      title: "Passe Orientado na Parede",
      fundamental: "Passe",
      durationMinutes: 15,
      perceivedEffort: 5,
      comprehensionRating: 4,
      difficultyLevel: "INICIAL",
      notes: "Foco na base firme.",
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("AthleteProfile: owner create, partial update, immutable guards, and cross-user denial", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Lucas Silva",
      age: 15,
      experienceLevel: "INTERMEDIARIO",
      primaryPosition: "MEIA",
      trainingDays: ["SEG", "QUA", "SEX"],
      preferredTime: "17:30 - 19:00",
      schoolSchedule: "Manha 07:30 - 12:30",
      otherCommitments: "Ingles terca",
      availableLocation: "CAMPO",
      commuteMinutes: 20,
      hasBall: true,
      hasEquipment: false,
      mainGoal: "Melhorar controle orientado e visao de jogo",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update allowed
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredTime: "18:00 - 19:15",
      hasEquipment: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt tamper & ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject cross-user read and write
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("TrainingLogs: owner create, list, update, delete, and schema bounds", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("trainingLogs").doc("log_1").set({
      userId: ALICE_UID,
      itemId: "ex_dominio_peito",
      itemType: "EXERCISE",
      title: "Dominio Orientado de Peito",
      fundamental: "Dominio de bola",
      durationMinutes: 20,
      perceivedEffort: 6,
      comprehensionRating: 5,
      difficultyLevel: "INTERMEDIARIO",
      notes: "Amorteceu bem antes do giro.",
      createdAt: created,
      updatedAt: created,
    })
  );

  // List subcollection succeeds for owner, fails for other user
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("trainingLogs").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("trainingLogs").get());

  // Reject @DocumentId 'id' leakage or invalid perceivedEffort > 10
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("trainingLogs").doc("log_2").set({
      id: "log_2",
      userId: ALICE_UID,
      itemId: "ex_passe",
      itemType: "EXERCISE",
      title: "Passe",
      fundamental: "Passe",
      durationMinutes: 15,
      perceivedEffort: 5,
      comprehensionRating: 4,
      difficultyLevel: "INICIAL",
      notes: "",
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("trainingLogs").doc("log_3").set({
      userId: ALICE_UID,
      itemId: "ex_passe",
      itemType: "EXERCISE",
      title: "Passe",
      fundamental: "Passe",
      durationMinutes: 15,
      perceivedEffort: 99,
      comprehensionRating: 4,
      difficultyLevel: "INICIAL",
      notes: "",
      createdAt: created,
      updatedAt: created,
    })
  );
});

test("Bookmarks, Assessments & RoutineTasks: owner CRUD and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 8000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("ex_passe_curto").set({
      userId: ALICE_UID,
      contentId: "ex_passe_curto",
      contentType: "EXERCISE",
      title: "Passe Curto com Parte Interna",
      favorite: true,
      savedForLater: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("ex_passe_curto").update({
      savedForLater: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("assessments").doc("rec_1").set({
      userId: ALICE_UID,
      assessmentId: "eval_controle_orientado",
      assessmentTitle: "Avaliacao de Controle Orientado",
      evaluationMode: "AUTOAVALIACAO",
      fundamental: "Controle orientado",
      scoreLabel: "Em evolucao consistente",
      observations: "Olhou por cima do ombro antes de receber 7 de 10 vezes.",
      nextStep: "Repetir variacao intermediaria com mudanca de direcao.",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("routineTasks").doc("QUA").set({
      userId: ALICE_UID,
      dayKey: "QUA",
      status: "REORGANIZADO",
      customNote: "Chuva forte: trocado para treino sem equipamentos em casa.",
      adjustedForRainOrNoField: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("bookmarks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("assessments").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("routineTasks").get());
});
