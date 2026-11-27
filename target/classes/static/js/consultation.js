const consultationForm = document.getElementById("consultation-form");
const historyPatient = document.getElementById("history-patient");
const historyBody = document.getElementById("history-body");
const visitContext = document.getElementById("visit-context");
const params = new URLSearchParams(window.location.search);
const appointmentId = params.get("appointmentId");
const patientId = params.get("patientId");

async function loadHistoryPatients() {
  try {
    const patients = await apiFetch("/api/patients");
    historyPatient.innerHTML = '<option value="">Select patient</option>' + patients.map(p => `<option value="${p.id}">${escapeHtml(p.name)} · ${escapeHtml(p.phone)}</option>`).join("");
    if (patientId && patients.some(p => String(p.id) === patientId)) {
      historyPatient.value = patientId;
      await loadHistory();
    }
  } catch (error) { showMessage(error.message, "error"); }
}

async function loadHistory() {
  if (!historyPatient.value) {
    historyBody.innerHTML = '<tr><td colspan="6" class="empty">Select a patient to view history.</td></tr>';
    return;
  }
  try { renderHistory(await apiFetch(`/api/patients/${historyPatient.value}/consultations`)); }
  catch (error) { showMessage(error.message, "error"); }
}

function renderHistory(items) {
  if (!items.length) {
    historyBody.innerHTML = '<tr><td colspan="6" class="empty">No completed consultations for this patient.</td></tr>';
    return;
  }
  historyBody.innerHTML = items.map(c => `<tr><td>${escapeHtml(formatDateTime(c.completedAt))}</td><td>${escapeHtml(formatDateTime(c.appointmentTime))}</td><td>${escapeHtml(c.doctorName)}</td><td>${escapeHtml(c.bloodPressure)}</td><td>${escapeHtml(c.temperature)} °F</td><td class="notes-cell">${escapeHtml(c.notes || "—")}</td></tr>`).join("");
}

async function submitConsultation(event) {
  event.preventDefault(); clearMessage();
  const form = new FormData(consultationForm);
  const request = { bloodPressure: form.get("bloodPressure").trim(), temperature: Number(form.get("temperature")), notes: form.get("notes").trim() || null };
  try {
    await apiFetch(`/api/appointments/${appointmentId}/consultation`, { method: "POST", body: JSON.stringify(request) });
    consultationForm.hidden = true;
    visitContext.textContent = "Consultation completed. The visit is now in the patient's history.";
    showMessage("Consultation saved and appointment marked complete.");
    await loadHistory();
  } catch (error) { showMessage(error.message, "error"); }
}

if (appointmentId && patientId) {
  consultationForm.hidden = false;
  visitContext.textContent = `Recording the consultation for appointment #${appointmentId}.`;
  consultationForm.addEventListener("submit", submitConsultation);
} else if (appointmentId || patientId) {
  visitContext.textContent = "The appointment link is incomplete. Start from the Appointments page.";
}
historyPatient.addEventListener("change", loadHistory);
loadHistoryPatients();
