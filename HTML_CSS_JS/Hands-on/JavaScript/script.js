// Store users
let users = [];

// Closure for counter
function counterClosure() {
    let count = 0;
    return function () {
        count++;
        document.getElementById("count").textContent = count;
    };
}

const updateCount = counterClosure();

// Form submit
document.getElementById("registrationForm").addEventListener("submit", function(e) {
    e.preventDefault();

    let name = document.getElementById("name").value;
    let email = document.getElementById("email").value;
    let event = document.getElementById("event").value;

    // Create object
    let user = {
        name: name,
        email: email,
        event: event,
        status: "Pending"
    };

    users.push(user);

    addToTable(user);
    updateCount();

    this.reset();
});

// Add row to table
function addToTable(user) {
    let tableBody = document.getElementById("tableBody");

    let row = document.createElement("tr");

    row.innerHTML = `
        <td>${user.name}</td>
        <td>${user.email}</td>
        <td>${user.event}</td>
        <td class="status">${user.status}</td>
        <td>
            <button class="approve">Approve</button>
            <button class="reject">Reject</button>
        </td>
    `;

    // Callbacks
    let approveBtn = row.querySelector(".approve");
    let rejectBtn = row.querySelector(".reject");
    let statusCell = row.querySelector(".status");

    approveBtn.addEventListener("click", function() {
        statusCell.textContent = "Approved";
    });

    rejectBtn.addEventListener("click", function() {
        statusCell.textContent = "Rejected";
    });

    tableBody.appendChild(row);
}