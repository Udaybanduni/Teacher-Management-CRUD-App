const baseUrl = "http://localhost:8080/teachers";

function addTeacher() {
    fetch(baseUrl, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            id: document.getElementById("id").value,
            name: document.getElementById("name").value,
            subject: document.getElementById("subject").value
        })
    }).then(() => getTeachers());
}

function getTeachers() {
    fetch(baseUrl)
        .then(res => res.json())
        .then(data => {
            let list = document.getElementById("teacherList");
            list.innerHTML = "";
            data.forEach(t => {
                list.innerHTML += `<li>${t.id} - ${t.name} (${t.subject})</li>`;
            });
        });
}

function updateTeacher() {
    const id = document.getElementById("id").value;
    fetch(`${baseUrl}/${id}`, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            id: id,
            name: document.getElementById("name").value,
            subject: document.getElementById("subject").value
        })
    }).then(() => getTeachers());
}

function deleteTeacher() {
    const id = document.getElementById("id").value;
    fetch(`${baseUrl}/${id}`, { method: "DELETE" })
        .then(() => getTeachers());
}
