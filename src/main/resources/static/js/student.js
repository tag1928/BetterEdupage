const API_BASE_URL = "http://localhost:8080";

const fetchJson = async (path) => {
  const response = await fetch(`${API_BASE_URL}${path}`);
  if (!response.ok) {
    throw new Error("Request failed");
  }
  return response.json();
};

const renderGrades = (grades, assignmentsBySubject) => {
  const body = document.getElementById("gradesTableBody");
  if (!body) return;
  body.innerHTML = "";
  grades.forEach((grade) => {
    const row = document.createElement("tr");
    const subjectCell = document.createElement("td");
    subjectCell.textContent = grade.subject || "";
    const assignmentCell = document.createElement("td");
    assignmentCell.textContent = assignmentsBySubject.get(grade.subject) || "";
    const gradeCell = document.createElement("td");
    gradeCell.textContent = grade.gradeValue != null ? String(grade.gradeValue) : "";
    row.appendChild(subjectCell);
    row.appendChild(assignmentCell);
    row.appendChild(gradeCell);
    body.appendChild(row);
  });
};

const loadGrades = async () => {
  const studentId = localStorage.getItem("studentId");
  const classRoom = localStorage.getItem("classRoom");
  if (!studentId) {
    alert("Please log in first.");
    window.location.href = "login.html";
    return;
  }

  try {
    const [grades, assignments] = await Promise.all([
      fetchJson(`/grade/student/${studentId}`),
      classRoom ? fetchJson(`/assignment/classroom/${classRoom}`) : Promise.resolve([]),
    ]);
    const assignmentsBySubject = new Map();
    assignments.forEach((assignment) => {
      if (!assignmentsBySubject.has(assignment.subject)) {
        assignmentsBySubject.set(assignment.subject, assignment.description || "");
      }
    });
    renderGrades(grades, assignmentsBySubject);
  } catch (error) {
    alert("Failed to load grades.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  loadGrades();
});
