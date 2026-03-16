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

const putJson = async (path, payload) => {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "PUT",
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

const getTeacherId = () => {
  return localStorage.getItem("teacherId") || "";
};

const renderStudents = (students) => {
  const list = document.getElementById("studentsList");
  if (!list) return;
  list.innerHTML = "";
  students.forEach((student) => {
    const id = student.ID || "";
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

const renderSearchResults = (students) => {
  const list = document.getElementById("searchResults");
  if (!list) return;
  list.innerHTML = "";
  students.forEach((student) => {
    const item = document.createElement("li");
    item.textContent = `${student.name || ""} ${student.surname || ""} ${student.classRoom || ""}`;
    list.appendChild(item);
  });
};

const renderClasses = (classes) => {
  const list = document.getElementById("classesList");
  if (!list) return;
  list.innerHTML = "";
  classes.forEach((classRoom) => {
    const item = document.createElement("li");
    item.textContent = classRoom;
    list.appendChild(item);
  });
};

const renderAssignments = (assignments) => {
  const select = document.getElementById("assignmentSelect");
  if (!select) return;
  select.innerHTML = "";
  assignments.forEach((assignment) => {
    const option = document.createElement("option");
    option.value = assignment.ID || "";
    option.dataset.subject = assignment.subject || "";
    option.textContent = `${assignment.title || ""} (${assignment.classRoom || ""})`;
    select.appendChild(option);
  });
};

const handleAssignmentSubmit = async (event) => {
  event.preventDefault();

  const teacherId = getTeacherId();
  if (!teacherId) {
    alert("Please log in first.");
    window.location.href = "login.html";
    return;
  }

  const classRoom = getValue("assignmentClassRoom");
  const subject = getValue("assignmentSubject");
  const title = getValue("assignmentTitle");
  const description = getValue("assignmentDescription");
  const deadlineValue = getValue("assignmentDeadline");

  if (!classRoom || !subject || !title || !description || !deadlineValue) {
    alert("Please fill in all assignment fields.");
    return;
  }

  const payload = {
    teacherID: teacherId,
    classRoom,
    subject,
    title,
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

const handleEditAssignment = async (event) => {
  event.preventDefault();
  const assignmentId = getValue("editAssignmentId");
  const payload = {
    classRoom: getValue("editAssignmentClassRoom"),
    subject: getValue("editAssignmentSubject"),
    title: getValue("editAssignmentTitle"),
    description: getValue("editAssignmentDescription"),
    deadline: getValue("editAssignmentDeadline")
      ? new Date(getValue("editAssignmentDeadline")).toISOString()
      : "",
  };
  try {
    await putJson(`/assignment/${assignmentId}`, payload);
    alert("Assignment updated successfully.");
  } catch (error) {
    alert("Assignment update failed.");
  }
};

const handleDeleteAssignment = async (event) => {
  event.preventDefault();
  const assignmentId = getValue("deleteAssignmentId");
  try {
    const response = await fetch(`${API_BASE_URL}/assignment/${assignmentId}`, { method: "DELETE" });
    if (!response.ok) {
      throw new Error("Request failed");
    }
    alert("Assignment deleted successfully.");
  } catch (error) {
    alert("Assignment deletion failed.");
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

const handleLoadClasses = async () => {
  const teacherId = getTeacherId();
  if (!teacherId) {
    alert("Please log in first.");
    window.location.href = "login.html";
    return;
  }
  try {
    const classes = await fetchJson(`/teacher/classes?teacherId=${teacherId}`);
    renderClasses(classes);
  } catch (error) {
    alert("Failed to load classes.");
  }
};

const handleSearchStudents = async (event) => {
  event.preventDefault();
  const name = getValue("searchStudentName");
  const surname = getValue("searchStudentSurname");
  const classRoom = getValue("searchStudentClassRoom");
  const query = new URLSearchParams({ name, surname, classRoom }).toString();
  try {
    const students = await fetchJson(`/student/search?${query}`);
    renderSearchResults(students);
  } catch (error) {
    alert("Student search failed.");
  }
};

const handleLoadAssignments = async () => {
  const classRoom = getValue("gradeAssignmentClassRoom");
  if (!classRoom) {
    alert("Please enter a classroom.");
    return;
  }
  try {
    const assignments = await fetchJson(`/assignment/classroom/${classRoom}`);
    renderAssignments(assignments);
  } catch (error) {
    alert("Failed to load assignments.");
  }
};

const handleAssignmentGradeSubmit = async (event) => {
  event.preventDefault();
  const studentID = getSelectedStudentId();
  const assignmentId = getValue("assignmentSelect");
  const assignmentSelect = document.getElementById("assignmentSelect");
  const selectedOption = assignmentSelect ? assignmentSelect.selectedOptions[0] : null;
  const subject = selectedOption ? selectedOption.dataset.subject || "" : "";
  const gradeValue = Number(getValue("assignmentGradeValue"));
  if (!studentID || !assignmentId || !gradeValue || !subject) {
    alert("Please select a student, assignment, and grade.");
    return;
  }
  const payload = {
    studentID,
    assignmentID: assignmentId,
    subject,
    gradeValue,
  };
  try {
    await postJson("/grade/post", payload);
    alert("Assignment grade submitted successfully.");
  } catch (error) {
    alert("Assignment grade submission failed.");
  }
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

  const editAssignmentForm = document.getElementById("editAssignmentForm");
  if (editAssignmentForm) {
    editAssignmentForm.addEventListener("submit", handleEditAssignment);
  }

  const deleteAssignmentForm = document.getElementById("deleteAssignmentForm");
  if (deleteAssignmentForm) {
    deleteAssignmentForm.addEventListener("submit", handleDeleteAssignment);
  }

  const loadStudentsButton = document.getElementById("loadStudents");
  if (loadStudentsButton) {
    loadStudentsButton.addEventListener("click", handleLoadStudents);
  }

  const loadClassesButton = document.getElementById("loadClasses");
  if (loadClassesButton) {
    loadClassesButton.addEventListener("click", handleLoadClasses);
  }

  const searchStudentForm = document.getElementById("searchStudentForm");
  if (searchStudentForm) {
    searchStudentForm.addEventListener("submit", handleSearchStudents);
  }

  const loadAssignmentsButton = document.getElementById("loadAssignments");
  if (loadAssignmentsButton) {
    loadAssignmentsButton.addEventListener("click", handleLoadAssignments);
  }

  const gradeAssignmentForm = document.getElementById("gradeAssignmentForm");
  if (gradeAssignmentForm) {
    gradeAssignmentForm.addEventListener("submit", handleAssignmentGradeSubmit);
  }

  const gradeForm = document.getElementById("gradeForm");
  if (gradeForm) {
    gradeForm.addEventListener("submit", handleGradeSubmit);
  }
});
