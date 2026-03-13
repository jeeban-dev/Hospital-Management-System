// =====================================================
// app.js
// Shared utility functions used across all pages
// =====================================================

// ---- Session Storage (logged-in patient) ----

function savePatientSession(patientData) {
  sessionStorage.setItem('loggedInPatient', JSON.stringify(patientData));
}

function getPatientSession() {
  const data = sessionStorage.getItem('loggedInPatient');
  return data ? JSON.parse(data) : null;
}

function clearPatientSession() {
  sessionStorage.removeItem('loggedInPatient');
}

function isLoggedIn() {
  return getPatientSession() !== null;
}

// ---- Show / Hide message boxes ----

// Shows a success or error message in a div with the given id
// type: 'success' or 'error'
function showMessage(elementId, message, type) {
  const el = document.getElementById(elementId);
  if (!el) return;
  el.textContent = message;
  el.className = 'message ' + type;
  el.style.display = 'block';
}

function hideMessage(elementId) {
  const el = document.getElementById(elementId);
  if (!el) return;
  el.style.display = 'none';
  el.textContent = '';
  el.className = 'message';
}

// Show field-level validation errors returned from backend
// errorsObj is a plain object like { email: "...", phone: "..." }
function showFieldErrors(errorsObj) {
  for (const field in errorsObj) {
    const errEl = document.getElementById('err-' + field);
    if (errEl) {
      errEl.textContent = errorsObj[field];
      errEl.style.display = 'block';
    }
    const inputEl = document.getElementById(field);
    if (inputEl) {
      inputEl.classList.add('input-error');
    }
  }
}

function clearAllFieldErrors(formId) {
  const form = document.getElementById(formId);
  if (!form) return;
  form.querySelectorAll('.field-error').forEach(el => {
    el.textContent = '';
    el.style.display = 'none';
  });
  form.querySelectorAll('.input-error').forEach(el => {
    el.classList.remove('input-error');
  });
}

// ---- Client-side validation helpers ----

function isValidEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

function isValidPhone(phone) {
  return /^[0-9]{10}$/.test(phone);
}

function isEmpty(value) {
  return !value || value.trim() === '';
}

// ---- Status badge HTML ----
// status is one of: PENDING, CONFIRMED, COMPLETED, CANCELLED
function getStatusBadge(status) {
  return '<span class="badge badge-' + status.toLowerCase() + '">' + status + '</span>';
}

// ---- Active nav link highlight ----
function setActiveNav() {
  const currentPage = window.location.pathname.split('/').pop();
  const navLinks = document.querySelectorAll('.nav a');
  navLinks.forEach(function(link) {
    if (link.getAttribute('href') === currentPage) {
      link.classList.add('active');
    }
  });
}

// ---- Update nav to show logged-in patient name ----
function updateNavForLoggedInUser() {
  const patient = getPatientSession();
  const navRight = document.getElementById('nav-right');
  if (!navRight) return;

  if (patient) {
    navRight.innerHTML =
      '<span class="nav-user">Hello, ' + patient.fullName + '</span>' +
      '<a href="appointments.html">My Appointments</a>' +
      '<a href="#" onclick="logout()">Logout</a>';
  } else {
    navRight.innerHTML =
      '<a href="login.html">Login</a>' +
      '<a href="register.html">Register</a>';
  }
}

function logout() {
  clearPatientSession();
  window.location.href = 'index.html';
}

// Run on every page load
document.addEventListener('DOMContentLoaded', function () {
  setActiveNav();
  updateNavForLoggedInUser();
});