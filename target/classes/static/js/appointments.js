const appointmentForm = document.getElementById("appointment-form");
const patientSelect = document.getElementById("patient-id");
const doctorSelect = document.getElementById("doctor-id");
const appointmentBody = document.getElementById("appointments-body");

function renderOptions(select, items, label) {
  select.innerHTML = `<option value="">Select ${label}</option>` + items.map(item =>
    `<option value="${item.id}">${escapeHtml(item.name)}${item.specialization ? ` · ${escapeHtml(item.specialization)}` : ""}</option>`).join("");
}

async function loadBookingChoices() {
  try {
    const [patients, doctors] = await Promise.all([apiFetch("/api/patients"), apiFetch("/api/doctors")]);
    renderOptions(patientSelect, patients, "patient");
    renderOptions(doctorSelect, doctors, "doctor");
  } catch (error) { showMessage(error.message, "error"); }
}

async function loadAppointments() {
  try { renderAppointments(await apiFetch("/api/appointments/today")); }
  catch (error) { showMessage(error.message, "error"); }
}

function renderAppointments(appointments) {
  if (!appointments.length) {
    appointmentBody.innerHTML = '<tr><td colspan="5" class="empty">No appointments scheduled for today.</td></tr>';
    return;
  }
  appointmentBody.innerHTML = appointments.map(a => {
    const action = a.status === "BOOKED"
      ? `<a class="button button-small" href="/consultation.html?appointmentId=${a.id}&amp;patientId=${a.patientId}">Start consultation</a>`
      : '<span class="muted">Visit recorded</span>';
    return `<tr><td>${escapeHtml(new Date(a.appointmentTime).toLocaleTimeString([], { hour: "2-digit", minute: "2-digit" }))}</td><td class="primary-cell">${escapeHtml(a.patientName)}</td><td>${escapeHtml(a.doctorName)}</td><td><span class="badge ${a.status === "BOOKED" ? "badge-blue" : "badge-green"}">${escapeHtml(a.status)}</span></td><td>${action}</td></tr>`;
  }).join("");
}

async function submitAppointment(event) {
  event.preventDefault(); clearMessage();
  const form = new FormData(appointmentForm);
  const appointment = { patientId: Number(form.get("patientId")), doctorId: Number(form.get("doctorId")), appointmentTime: form.get("appointmentTime") };
  try {
    await apiFetch("/api/appointments", { method: "POST", body: JSON.stringify(appointment) });
    appointmentForm.reset();
    showMessage("Appointment booked successfully.");
    await loadAppointments();
  } catch (error) { showMessage(error.message, "error"); }
}

document.getElementById("today-label").textContent = new Date().toLocaleDateString([], { dateStyle: "full" });
appointmentForm.addEventListener("submit", submitAppointment);
loadBookingChoices();
loadAppointments();
