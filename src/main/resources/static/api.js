// =====================================================
// api.js
// All fetch() calls to Spring Boot backend
// Base URL: http://localhost:8080
// ApiResponse structure: { success, message, data, timestamp }
// =====================================================

const BASE_URL = 'http://localhost:8080/api';

// Generic fetch wrapper
// Returns the parsed JSON from backend (the ApiResponse object)
async function apiCall(method, endpoint, body = null) {
  const options = {
    method: method,
    headers: {
      'Content-Type': 'application/json'
    }
  };
  if (body) {
    options.body = JSON.stringify(body);
  }

  try {
    const response = await fetch(BASE_URL + endpoint, options);
    const json = await response.json();
    return json; // returns { success, message, data, timestamp }
  } catch (error) {
    return {
      success: false,
      message: 'Cannot connect to server. Make sure Spring Boot is running on port 8080.',
      data: null
    };
  }
}

// =====================================================
// PATIENT API
// =====================================================

// POST /api/patients/register
// Body: { fullName, email, password, phone, dateOfBirth, gender, address, bloodGroup }
function registerPatient(payload) {
  return apiCall('POST', '/patients/register', payload);
}

// POST /api/patients/login
// Body: { email, password }
function loginPatient(payload) {
  return apiCall('POST', '/patients/login', payload);
}

// GET /api/patients
function getAllPatients() {
  return apiCall('GET', '/patients');
}

// GET /api/patients/{id}
function getPatientById(id) {
  return apiCall('GET', '/patients/' + id);
}

// =====================================================
// DOCTOR API
// =====================================================

// GET /api/doctors
function getAllDoctors() {
  return apiCall('GET', '/doctors');
}

// GET /api/doctors/active
function getActiveDoctors() {
  return apiCall('GET', '/doctors/active');
}

// GET /api/doctors/{id}
function getDoctorById(id) {
  return apiCall('GET', '/doctors/' + id);
}

// POST /api/doctors
// Body: { fullName, specialization, email, phone, qualification, experienceYears, availableDays, consultationFee }
function addDoctor(payload) {
  return apiCall('POST', '/doctors', payload);
}

// PUT /api/doctors/{id}
function updateDoctor(id, payload) {
  return apiCall('PUT', '/doctors/' + id, payload);
}

// DELETE /api/doctors/{id}  (deactivates the doctor)
function deactivateDoctor(id) {
  return apiCall('DELETE', '/doctors/' + id);
}

// =====================================================
// APPOINTMENT API
// =====================================================

// GET /api/appointments
function getAllAppointments() {
  return apiCall('GET', '/appointments');
}

// GET /api/appointments/{id}
function getAppointmentById(id) {
  return apiCall('GET', '/appointments/' + id);
}

// GET /api/appointments/patient/{patientId}
function getAppointmentsByPatient(patientId) {
  return apiCall('GET', '/appointments/patient/' + patientId);
}

// GET /api/appointments/doctor/{doctorId}
function getAppointmentsByDoctor(doctorId) {
  return apiCall('GET', '/appointments/doctor/' + doctorId);
}

// POST /api/appointments
// Body: { patientId, doctorId, appointmentDate, appointmentTime, reasonForVisit, notes }
// appointmentDate format: "yyyy-MM-dd"
// appointmentTime format: "HH:mm"
function bookAppointment(payload) {
  return apiCall('POST', '/appointments', payload);
}

// PUT /api/appointments/{id}/cancel
function cancelAppointment(id) {
  return apiCall('PUT', '/appointments/' + id + '/cancel');
}

// PUT /api/appointments/{id}/confirm
function confirmAppointment(id) {
  return apiCall('PUT', '/appointments/' + id + '/confirm');
}

// PUT /api/appointments/{id}/complete
function completeAppointment(id) {
  return apiCall('PUT', '/appointments/' + id + '/complete');
}

// =====================================================
// DASHBOARD API
// =====================================================

// GET /api/dashboard/stats
// Returns: { totalPatients, totalDoctors, totalAppointments, pendingAppointments,
//            confirmedAppointments, cancelledAppointments, completedAppointments,
//            todayAppointments, activeDoctors }
function getDashboardStats() {
  return apiCall('GET', '/dashboard/stats');
}