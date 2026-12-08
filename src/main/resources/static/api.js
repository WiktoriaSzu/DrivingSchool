export const apiBaseUrl = "api/students";
export const instructorsApiUrl = "api/instructor";

export function csrfToken() {
    const match = document.cookie.match(/(?:^|; )XSRF-TOKEN=([^;]*)/);
    return match ? decodeURIComponent(match[1]) : "";
}

$.ajaxSetup({
    beforeSend: (xhr) => xhr.setRequestHeader("X-XSRF-TOKEN", csrfToken())
});

export function getStudents(callback) {
    $.get(apiBaseUrl, callback);
}

export function getInstructors(callback) {
    $.get(instructorsApiUrl, callback);
}

export function createStudent (studentData, callback){
    $.ajax({
        url: apiBaseUrl,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(studentData),
        success: callback
    })
}

export function deleteStudent(id, callback) {
    if (confirm("Are you sure you want to delete this student?")) {
        $.ajax({
            url: `${apiBaseUrl}/${id}`,
            type: "DELETE",
            success: callback,
            error: function (xhr) {
                console.error("Failed to delete student:", xhr.responseText);
                alert("The student could not be deleted.");
            }
        });
    }
}

export function saveStudent (studentData, id, callback){
    const url = id ? `${apiBaseUrl}/${id}` : apiBaseUrl;
    const method = id ? "PUT" : "POST";

    $.ajax({
        url: url,
        type: method,
        contentType: "application/json",
        data: JSON.stringify(studentData),
        success: callback,
        error: () => alert("The student could not be saved. Check the values you entered.")
    });
}

export function createInstructor(instructorData, callback) {
    $.ajax({
        url: instructorsApiUrl,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(instructorData),
        success: callback,
        error: function (xhr) {
            console.error("Failed to add instructor:", xhr.responseText);
            alert("The instructor could not be added. Check that the name is not already taken.");
        }
    });
}

export function updateInstructor(instructorName, instructorData, callback) {
    $.ajax({
        url: `${instructorsApiUrl}/${encodeURIComponent(instructorName)}`,
        method: "PUT",
        contentType: "application/json",
        data: JSON.stringify(instructorData),
        success: callback,
        error: function (xhr) {
            console.error("Failed to update instructor:", xhr.responseText);
            alert("The instructor could not be updated.");
        }
    });
}

export function deleteInstructor(instructorName, callback) {
    $.ajax({
        url: `${instructorsApiUrl}/${encodeURIComponent(instructorName)}`,
        method: "DELETE",
        success: callback,
        error: function (xhr) {
            console.error("Failed to delete instructor:", xhr.responseText);
            alert("The instructor could not be deleted.");
        }
    });
}

export function saveStudentComment(id, comment, callback) {
    $.ajax({
        url: `${apiBaseUrl}/${id}/comment`,
        method: "PUT",
        contentType: "application/json",
        data: JSON.stringify({comment}),
        success: callback,
        error: function (xhr) {
            console.error("Failed to save comment:", xhr.responseText);
            alert("The comment could not be saved.");
        }
    });
}
