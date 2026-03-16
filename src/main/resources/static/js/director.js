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
  return response;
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
  return response;
};

const deleteRequest = async (path) => {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "DELETE",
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

const renderList = (elementId, items, formatter) => {
  const list = document.getElementById(elementId);
  if (!list) return;
  list.innerHTML = "";
  items.forEach((item) => {
    const li = document.createElement("li");
    li.textContent = formatter(item);
    list.appendChild(li);
  });
};

const handleCreateTeacher = async (event) => {
  event.preventDefault();
  const payload = {
    name: getValue("teacherName"),
    surname: getValue("teacherSurname"),
    teachesSubject: getValue("teacherSubject"),
    phoneNumber: getValue("teacherPhone"),
    email: getValue("teacherEmail"),
    username: getValue("teacherUsername"),
    password: getValue("teacherPassword"),
  };
  try {
    await postJson("/director/teachers", payload);
    alert("Teacher created successfully.");
  } catch (error) {
    alert("Teacher creation failed.");
  }
};

const handleCreateStudent = async (event) => {
  event.preventDefault();
  const payload = {
    name: getValue("studentName"),
    surname: getValue("studentSurname"),
    classRoom: getValue("studentClassRoom"),
    email: getValue("studentEmail"),
    phoneNumber: getValue("studentPhone"),
    parentEmail: getValue("parentEmail"),
    parentPhoneNumber: getValue("parentPhone"),
    username: getValue("studentUsername"),
    password: getValue("studentPassword"),
  };
  try {
    await postJson("/director/students", payload);
    alert("Student created successfully.");
  } catch (error) {
    alert("Student creation failed.");
  }
};

const handleEditTeacher = async (event) => {
  event.preventDefault();
  const teacherId = getValue("editTeacherId");
  const payload = {
    name: getValue("editTeacherName"),
    surname: getValue("editTeacherSurname"),
    teachesSubject: getValue("editTeacherSubject"),
    phoneNumber: getValue("editTeacherPhone"),
    email: getValue("editTeacherEmail"),
    username: getValue("editTeacherUsername"),
    password: getValue("editTeacherPassword"),
  };
  try {
    await putJson(`/director/teachers/${teacherId}`, payload);
    alert("Teacher updated successfully.");
  } catch (error) {
    alert("Teacher update failed.");
  }
};

const handleEditStudent = async (event) => {
  event.preventDefault();
  const studentId = getValue("editStudentId");
  const payload = {
    name: getValue("editStudentName"),
    surname: getValue("editStudentSurname"),
    classRoom: getValue("editStudentClassRoom"),
    email: getValue("editStudentEmail"),
    phoneNumber: getValue("editStudentPhone"),
    parentEmail: getValue("editParentEmail"),
    parentPhoneNumber: getValue("editParentPhone"),
    username: getValue("editStudentUsername"),
    password: getValue("editStudentPassword"),
  };
  try {
    await putJson(`/director/students/${studentId}`, payload);
    alert("Student updated successfully.");
  } catch (error) {
    alert("Student update failed.");
  }
};

const handleDeactivateTeacher = async (event) => {
  event.preventDefault();
  const teacherId = getValue("deactivateTeacherId");
  try {
    await postJson(`/director/teachers/${teacherId}/deactivate`, {});
    alert("Teacher deactivated successfully.");
  } catch (error) {
    alert("Teacher deactivation failed.");
  }
};

const handleDeactivateStudent = async (event) => {
  event.preventDefault();
  const studentId = getValue("deactivateStudentId");
  try {
    await postJson(`/director/students/${studentId}/deactivate`, {});
    alert("Student deactivated successfully.");
  } catch (error) {
    alert("Student deactivation failed.");
  }
};

const handleDeleteTeacher = async (event) => {
  event.preventDefault();
  const teacherId = getValue("deleteTeacherId");
  try {
    await deleteRequest(`/director/teachers/${teacherId}`);
    alert("Teacher deleted successfully.");
  } catch (error) {
    alert("Teacher deletion failed.");
  }
};

const handleDeleteStudent = async (event) => {
  event.preventDefault();
  const studentId = getValue("deleteStudentId");
  try {
    await deleteRequest(`/director/students/${studentId}`);
    alert("Student deleted successfully.");
  } catch (error) {
    alert("Student deletion failed.");
  }
};

const handleLoadTeachers = async (active, listId) => {
  try {
    const teachers = await fetchJson(`/director/teachers?active=${active}`);
    renderList(listId, teachers, (teacher) => `${teacher.ID || ""} ${teacher.name} ${teacher.surname}`);
  } catch (error) {
    alert("Failed to load teachers.");
  }
};

const handleLoadStudents = async (active, listId) => {
  try {
    const students = await fetchJson(`/director/students?active=${active}`);
    renderList(listId, students, (student) => `${student.ID || ""} ${student.name} ${student.surname}`);
  } catch (error) {
    alert("Failed to load students.");
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const createTeacherForm = document.getElementById("createTeacherForm");
  if (createTeacherForm) {
    createTeacherForm.addEventListener("submit", handleCreateTeacher);
  }

  const createStudentForm = document.getElementById("createStudentForm");
  if (createStudentForm) {
    createStudentForm.addEventListener("submit", handleCreateStudent);
  }

  const editTeacherForm = document.getElementById("editTeacherForm");
  if (editTeacherForm) {
    editTeacherForm.addEventListener("submit", handleEditTeacher);
  }

  const editStudentForm = document.getElementById("editStudentForm");
  if (editStudentForm) {
    editStudentForm.addEventListener("submit", handleEditStudent);
  }

  const deactivateTeacherForm = document.getElementById("deactivateTeacherForm");
  if (deactivateTeacherForm) {
    deactivateTeacherForm.addEventListener("submit", handleDeactivateTeacher);
  }

  const deactivateStudentForm = document.getElementById("deactivateStudentForm");
  if (deactivateStudentForm) {
    deactivateStudentForm.addEventListener("submit", handleDeactivateStudent);
  }

  const deleteTeacherForm = document.getElementById("deleteTeacherForm");
  if (deleteTeacherForm) {
    deleteTeacherForm.addEventListener("submit", handleDeleteTeacher);
  }

  const deleteStudentForm = document.getElementById("deleteStudentForm");
  if (deleteStudentForm) {
    deleteStudentForm.addEventListener("submit", handleDeleteStudent);
  }

  const loadActiveTeachers = document.getElementById("loadActiveTeachers");
  if (loadActiveTeachers) {
    loadActiveTeachers.addEventListener("click", () => handleLoadTeachers(true, "activeTeachersList"));
  }

  const loadInactiveTeachers = document.getElementById("loadInactiveTeachers");
  if (loadInactiveTeachers) {
    loadInactiveTeachers.addEventListener("click", () => handleLoadTeachers(false, "inactiveTeachersList"));
  }

  const loadActiveStudents = document.getElementById("loadActiveStudents");
  if (loadActiveStudents) {
    loadActiveStudents.addEventListener("click", () => handleLoadStudents(true, "activeStudentsList"));
  }

  const loadInactiveStudents = document.getElementById("loadInactiveStudents");
  if (loadInactiveStudents) {
    loadInactiveStudents.addEventListener("click", () => handleLoadStudents(false, "inactiveStudentsList"));
  }
});
