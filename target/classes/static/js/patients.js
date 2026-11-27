const patientForm = document.getElementById("patient-form");
const patientsBody = document.getElementById("patients-body");
const searchInput = document.getElementById("search");
let searchTimer;

async function loadPatients() {
  const query = searchInput.value.trim();
  try {
    const patients = await apiFetch(`/api/patients${query ? `?search=${encodeURIComponent(query)}` : ""}`);
    renderPatients(patients);
  } catch (error) { showMessage(error.message, "error"); }
}

function renderPatients(patients) {
  if (!patients.length) {
    patientsBody.innerHTML = '<tr><td colspan="4" class="empty">No patients found.</td></tr>';
    return;
  }
  patientsBody.innerHTML = patients.map(p => `<tr><td class="primary-cell">${escapeHtml(p.name)}</td><td>${escapeHtml(p.gender)}</td><td>${p.age}</td><td>${escapeHtml(p.phone)}</td></tr>`).join("");
}

async function submitPatient(event) {
  event.preventDefault(); clearMessage();
  const form = new FormData(patientForm);
  const patient = { name: form.get("name").trim(), gender: form.get("gender"), age: Number(form.get("age")), phone: form.get("phone").trim() };
  try {
    await apiFetch("/api/patients", { method: "POST", body: JSON.stringify(patient) });
    patientForm.reset();
    showMessage("Patient registered successfully.");
    await loadPatients();
  } catch (error) { showMessage(error.message, "error"); }
}

patientForm.addEventListener("submit", submitPatient);
searchInput.addEventListener("input", () => { clearTimeout(searchTimer); searchTimer = setTimeout(loadPatients, 250); });
loadPatients();
