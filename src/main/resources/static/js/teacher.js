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

const fetchJson = async (path) => {
  const response = await fetch(`${API_BASE_URL}${path}`);
  if (!response.ok) {
    throw new Error("Request failed");
  }
  return response.json();
};

const renderStudents = (students) => {
  const list = document.getElementById("studentsList");
  if (!list) return;
  list.innerHTML = "";
  students.forEach((student) => {
    const id = student.ID || student.id;
    const name = student.name || "";
    const surname = student.surname || "";
    const classRoom = student.classRoom || "";
    const item = document.createElement("li");
    const label = document.createElement("label");
    const radio = document.createElement("input");
    radio.type = "radio";
    radio.name = "selectedStudent";
    radio.value = id;
    label.appendChild(radio);
    label.appendChild(document.createTextNode(` ${name} ${surname} (${classRoom})`));
    item.appendChild(label);
    list.appendChild(item);
  });
};

const handleAssignmentSubmit = async (event) => {
  event.preventDefault();

  const classRoom = getValue("assignmentClassRoom");
  const subject = getValue("assignmentSubject");
  const description = getValue("assignmentDescription");
  const deadlineValue = getValue("assignmentDeadline");

  if (!classRoom || !subject || !description || !deadlineValue) {
    alert("Please fill in all assignment fields.");
    return;
  }

  const payload = {
    grade: classRoom,
    subject,
    description,
    deadline: new Date(deadlineValue).toISOString(),
  };

  try {
    await postJson("/assignment/post", payload);
    alert("Assignment created successfully.");
  } catch (error) {
    alert("Assignment creation failed.");
  }
};

const handleLoadStudents = async () => {
  const classRoom = getValue("studentsClassRoom");
  if (!classRoom) {
    alert("Please enter a classroom.");
    return;
  }

  try {
    const students = await fetchJson(`/student/classroom/${classRoom}`);
    renderStudents(students);
  } catch (error) {
    alert("Failed to load students.");
  }
};

const getSelectedStudentId = () => {
  const selected = document.querySelector("input[name='selectedStudent']:checked");
  return selected ? selected.value : "";
};

const handleGradeSubmit = async (event) => {
  event.preventDefault();

  const studentID = getSelectedStudentId();
  const subject = getValue("gradeSubject");
  const gradeValue = Number(getValue("gradeValue"));

  if (!studentID || !subject || !gradeValue) {
    alert("Please select a student and fill in grade fields.");
    return;
  }

  const payload = {
    studentID,
    subject,
    gradeValue,
  };

  try {
    await postJson("/grade/post", payload);
    alert("Grade submitted successfully.");
  } catch (error) {
    alert("Grade submission failed.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const assignmentForm = document.getElementById("assignmentForm");
  if (assignmentForm) {
    assignmentForm.addEventListener("submit", handleAssignmentSubmit);
  }

  const loadStudentsButton = document.getElementById("loadStudents");
  if (loadStudentsButton) {
    loadStudentsButton.addEventListener("click", handleLoadStudents);
  }

  const gradeForm = document.getElementById("gradeForm");
  if (gradeForm) {
    gradeForm.addEventListener("submit", handleGradeSubmit);
  }
});
