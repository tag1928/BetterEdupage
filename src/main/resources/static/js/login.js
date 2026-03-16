const API_BASE_URL = "http://localhost:8080";

let selectedRole = "student";

const setRole = (role) => {
  selectedRole = role;
};

const getValue = (id) => {
  const element = document.getElementById(id);
  return element ? element.value.trim() : "";
};

const postAuth = async (path, params) => {
  const query = new URLSearchParams(params).toString();
  const response = await fetch(`${API_BASE_URL}${path}?${query}`, {
    method: "POST",
  });
  if (!response.ok) {
    throw new Error("Authentication failed");
  }
  return response;
};

const handleLogin = async (event) => {
  event.preventDefault();

  const username = getValue("loginUsername");
  const password = getValue("loginPassword");

  if (!username || !password) {
    alert("Please enter username and password.");
    return;
  }

  let path = "/student/login";
  if (selectedRole === "teacher") {
    path = "/teacher/login";
  } else if (selectedRole === "director") {
    path = "/director/login";
  }

  try {
    const response = await postAuth(path, { username, password });
    alert("Login successful.");
    if (selectedRole === "teacher") {
      const data = await response.json();
      localStorage.setItem("teacherId", data.teacherId || "");
      window.location.href = "teacher.html";
    } else if (selectedRole === "director") {
      const data = await response.json();
      localStorage.setItem("directorId", data.directorId || "");
      localStorage.setItem("schoolId", data.schoolId || "");
      window.location.href = "director.html";
    } else {
      const data = await response.json();
      localStorage.setItem("studentId", data.studentId || "");
      localStorage.setItem("classRoom", data.classRoom || "");
      window.location.href = "student.html";
    }
  } catch (error) {
    alert("Login failed.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const studentToggle = document.getElementById("studentLoginToggle");
  if (studentToggle) {
    studentToggle.addEventListener("click", () => setRole("student"));
  }

  const teacherToggle = document.getElementById("teacherLoginToggle");
  if (teacherToggle) {
    teacherToggle.addEventListener("click", () => setRole("teacher"));
  }

  const directorToggle = document.getElementById("directorLoginToggle");
  if (directorToggle) {
    directorToggle.addEventListener("click", () => setRole("director"));
  }

  const form = document.getElementById("loginForm");
  if (form) {
    form.addEventListener("submit", handleLogin);
  }
});
