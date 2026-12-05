const API_URL = "http://localhost:8081/api/employees";

// Add Employee
document.getElementById("employeeForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const employee = {
        employeeId: document.getElementById("employeeId").value,
        employeeName: document.getElementById("employeeName").value,
        email: document.getElementById("email").value,
        designation: document.getElementById("designation").value,
        department: document.getElementById("department").value,
        salary: document.getElementById("salary").value,
        joiningDate: document.getElementById("joiningDate").value
    };

    const response = await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    });

    const data = await response.json();
    alert("Employee Added Successfully");
    loadEmployees();
});

// Get All Employees
async function loadEmployees() {
    const response = await fetch(API_URL);
    const employees = await response.json();

    let rows = "";

    employees.forEach(emp => {
        rows += `
        <tr>
            <td>${emp.employeeId}</td>
            <td>${emp.employeeName}</td>
            <td>${emp.email}</td>
            <td>${emp.designation}</td>
            <td>${emp.department}</td>
            <td>${emp.salary}</td>
            <td>${emp.joiningDate}</td>
            <td>
                <button onclick="findEmployee(${emp.employeeId})">
                    View
                </button>

                <button onclick="deleteEmployee(${emp.employeeId})">
                    Delete
                </button>
            </td>
        </tr>
        `;
    });

    document.getElementById("employeeTable").innerHTML = rows;
}

// Get Employee By Id
async function findEmployee(id) {

    const response = await fetch(`${API_URL}/${id}`);

    if(response.ok){
        const emp = await response.json();

        alert(
            "ID : " + emp.employeeId +
            "\nName : " + emp.employeeName +
            "\nEmail : " + emp.email +
            "\nDesignation : " + emp.designation +
            "\nDepartment : " + emp.department +
            "\nSalary : " + emp.salary
        );
    }else{
        alert("Employee Not Found");
    }
}

// Update Employee
async function updateEmployee() {

    const id = document.getElementById("employeeId").value;

    const employee = {
        employeeId: id,
        employeeName: document.getElementById("employeeName").value,
        email: document.getElementById("email").value,
        designation: document.getElementById("designation").value,
        department: document.getElementById("department").value,
        salary: document.getElementById("salary").value,
        joiningDate: document.getElementById("joiningDate").value
    };

    const response = await fetch(`${API_URL}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    });

    if(response.ok){
        alert("Employee Updated Successfully");
        loadEmployees();
    }else{
        alert("Update Failed");
    }
}

// Delete Employee
async function deleteEmployee(id) {

    const response = await fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    });

    const message = await response.text();

    alert(message);
    loadEmployees();
}

// Load data on page open
window.onload = loadEmployees;