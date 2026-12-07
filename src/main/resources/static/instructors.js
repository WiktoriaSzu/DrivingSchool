import {getStudents, getInstructors, createInstructor, updateInstructor, deleteInstructor} from "./api.js";

$("#fetchInstructors").on("click", loadInstructors);
$("#nameInput, #carNrInput").on("keyup", filterRows);
$("#CarNr").on("click", () => sortColumn(2));
$("#StudentCount").on("click", () => sortColumn(3));
loadInstructors();

function loadInstructors() {
    getInstructors((instructors) => {
        getStudents((students) => {
            const tableBody = $("#instructorTable");
            tableBody.empty();
            instructors.forEach((instructor) => {
                const studentCount = students
                    .filter((student) => student.instructorName === instructor.instructorName)
                    .length;

                tableBody.append(
                    $("<tr>")
                        .data("instructor", instructor)
                        .data("student-count", studentCount)
                        .append(
                            $("<td>").text(instructor.instructorName),
                            $("<td>").text(instructor.comment ?? ""),
                            $("<td>").text(instructor.carNr),
                            $("<td>").text(studentCount),
                            $("<td>").addClass("action-cell").append(
                                $("<button>").addClass("btn btn-info btn-sm edit-instructor").text("Edit"),
                                $("<button>").addClass("btn btn-warning btn-sm delete-instructor").text("Delete")
                            )
                        )
                );
            });
            filterRows();
        });
    });
}

function filterRows() {
    const name = $("#nameInput").val().toUpperCase();
    const carNr = $("#carNrInput").val().toUpperCase();
    $("#instructorTable tr").each(function () {
        const cells = $(this).children("td");
        $(this).toggle(
            cells.eq(0).text().toUpperCase().includes(name) && cells.eq(2).text().toUpperCase().includes(carNr)
        );
    });
}

// Sorts ascending first; clicking the same header again reverses the order.
let sortState = {column: null, ascending: true};

function sortColumn(column) {
    sortState = {column, ascending: sortState.column === column ? !sortState.ascending : true};
    // numeric: true keeps "2" before "10" in text values
    const compare = (a, b) => a.cells[column].textContent
        .localeCompare(b.cells[column].textContent, undefined, {numeric: true});
    const rows = $("#instructorTable tr").get();
    rows.sort((a, b) => sortState.ascending ? compare(a, b) : compare(b, a));
    $("#instructorTable").append(rows);
}

$("#addInstructorForm").on("submit", function (event) {
    event.preventDefault();

    createInstructor({
        instructorName: $("#addInstructorName").val().trim(),
        comment: $("#addInstructorComment").val(),
        carNr: $("#addInstructorCarNr").val().trim(),
    }, () => {
        alert("Instructor added!");
        this.reset();
        loadInstructors();
    });
});

$("#instructorTable").on("click", ".edit-instructor", function () {
    const instructor = $(this).closest("tr").data("instructor");
    $("#editInstructorName").val(instructor.instructorName);
    $("#editInstructorComment").val(instructor.comment);
    $("#editInstructorCarNr").val(instructor.carNr);
    $("#instructorModal").modal("show");
});

$("#editInstructorForm").on("submit", function (event) {
    event.preventDefault();

    const instructorName = $("#editInstructorName").val();
    updateInstructor(instructorName, {
        instructorName,
        comment: $("#editInstructorComment").val(),
        carNr: $("#editInstructorCarNr").val().trim(),
    }, () => {
        alert("Instructor updated!");
        $("#instructorModal").modal("hide");
        loadInstructors();
    });
});

$("#instructorTable").on("click", ".delete-instructor", function () {
    const row = $(this).closest("tr");
    const {instructorName} = row.data("instructor");
    const studentCount = row.data("student-count");
    const warning = studentCount > 0
        ? `\n\nStudents still assigned to this instructor: ${studentCount}. You will need to pick a new instructor for them.`
        : "";

    if (confirm(`Are you sure you want to delete ${instructorName}?${warning}`)) {
        deleteInstructor(instructorName, loadInstructors);
    }
});
