function validateRegistration() {
  const phone = document.getElementById('phone').value.trim();
  const age = Number(document.getElementById('age').value);
  if (!/^[0-9]{10}$/.test(phone)) {
    alert('Please enter a valid 10-digit phone number.');
    return false;
  }
  if (age < 18 || age > 65) {
    alert('Age must be between 18 and 65.');
    return false;
  }
  return true;
}
