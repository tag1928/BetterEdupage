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

const renderAssignments = (assignments) => {
  const list = document.getElementById("assignmentsList");
  if (!list) return;
  list.innerHTML = "";
  assignments.forEach((assignment) => {
    const item = document.createElement("li");
    item.textContent = `${assignment.subject || ""} - ${assignment.title || ""} (Due: ${assignment.deadline || ""})`;
    list.appendChild(item);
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
        assignmentsBySubject.set(assignment.subject, assignment.title || "");
      }
    });
    renderGrades(grades, assignmentsBySubject);
    renderAssignments(assignments);
  } catch (error) {
    alert("Failed to load grades.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  loadGrades();

  const filterButton = document.getElementById("filterAssignments");
  if (filterButton) {
    filterButton.addEventListener("click", async () => {
      const classRoom = localStorage.getItem("classRoom");
      const subjectFilter = document.getElementById("assignmentSubjectFilter");
      const filterValue = subjectFilter ? subjectFilter.value.trim().toLowerCase() : "";
      if (!classRoom) return;
      try {
        const assignments = await fetchJson(`/assignment/classroom/${classRoom}`);
        const filtered = filterValue
          ? assignments.filter((assignment) => (assignment.subject || "").toLowerCase().includes(filterValue))
          : assignments;
        renderAssignments(filtered);
      } catch (error) {
        alert("Failed to load assignments.");
      }
    });
  }
});
