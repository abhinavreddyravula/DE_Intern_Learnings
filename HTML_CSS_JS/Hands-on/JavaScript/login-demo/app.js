
// USER LOGIN SIMULATION


// Fake database (custom objects)
const users = [
    { username: "admin", password: "1234" },
    { username: "sai", password: "pass" }
];


// PROMISE FUNCTION (ASYNC TASK)

function loginUser(username, password) {
    return new Promise((resolve, reject) => {

        console.log("Checking credentials...");

        // Simulate server delay
        setTimeout(() => {

            // Find user
            const user = users.find(u => u.username === username);

            // Conditions
            if (!user) {
                reject("User not found ❌");
            } else if (user.password !== password) {
                reject("Incorrect password ❌");
            } else {
                resolve("Login successful ✅");
            }

        }, 2000); // 2 seconds delay
    });
}


// ASYNC / AWAIT FUNCTION

async function handleLogin(username, password) {
    try {
        const result = await loginUser(username, password);
        console.log(result);
    } catch (error) {
        console.log(error);
    }
}


// FUNCTION CALLS (TEST CASES)


// Correct login
handleLogin("admin", "1234");

// Wrong password
handleLogin("admin", "wrong");

// User not found
handleLogin("unknown", "1234");

handleLogin()