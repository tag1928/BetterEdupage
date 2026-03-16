const API_BASE_URL = "http://localhost:8080";

const getValue = (id) => {
  const element = document.getElementById(id);
  return element ? element.value.trim() : "";
};

const postJson = async (path, payload) => {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(payload),
  });

  if (!response.ok) {
    throw new Error("Request failed");
  }
};

const handleDirectorRegister = async (event) => {
  event.preventDefault();

  const payload = {
    schoolName: getValue("schoolName"),
    schoolAddress: getValue("schoolAddress"),
    name: getValue("directorName"),
    surname: getValue("directorSurname"),
    phoneNumber: getValue("directorPhoneNumber"),
    email: getValue("directorEmail"),
    username: getValue("directorUsername"),
    password: getValue("directorPassword"),
  };

  if (!payload.schoolName || !payload.schoolAddress || !payload.name || !payload.surname) {
    alert("Please fill in all required fields.");
    return;
  }

  try {
    await postJson("/director/register", payload);
    alert("School registered successfully.");
  } catch (error) {
    alert("School registration failed.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("directorRegisterForm");
  if (form) {
    form.addEventListener("submit", handleDirectorRegister);
  }
});
