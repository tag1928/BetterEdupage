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

const handleStudentSubmit = async (event) => {
  event.preventDefault();

  const payload = {
    name: getValue("studentName"),
    surname: getValue("studentSurname"),
    grade: getValue("studentGrade"),
    parentEmail: getValue("parentEmail"),
    parentPhoneNumber: Number(getValue("parentPhone")),
    username: getValue("studentUsername"),
    password: getValue("studentPassword"),
  };

  if (!payload.name || !payload.surname || !payload.grade) {
    alert("Please fill in all required student fields.");
    return;
  }

  try {
    await postJson("/student/register", payload);
    alert("Student registered successfully.");
  } catch (error) {
    alert("Student registration failed.");
  }
};

const handleTeacherSubmit = async (event) => {
  event.preventDefault();

  const payload = {
    name: getValue("teacherName"),
    surname: getValue("teacherSurname"),
    teachesSubject: getValue("teacherSubject"),
    email: getValue("teacherEmail"),
    username: getValue("teacherUsername"),
    password: getValue("teacherPassword"),
  };

  if (!payload.name || !payload.surname || !payload.teachesSubject) {
    alert("Please fill in all required teacher fields.");
    return;
  }

  try {
    await postJson("/teacher/register", payload);
    alert("Teacher registered successfully.");
  } catch (error) {
    alert("Teacher registration failed.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const studentForm = document.getElementById("studentForm");
  if (studentForm) {
    studentForm.addEventListener("submit", handleStudentSubmit);
  }

  const teacherForm = document.getElementById("teacherForm");
  if (teacherForm) {
    teacherForm.addEventListener("submit", handleTeacherSubmit);
  }
});
