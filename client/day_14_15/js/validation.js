
 
// Get input value using possible element IDs

function getValue(ids) {
 
    if (typeof document === "undefined") {

        return "";

    }
 
    for (let i = 0; i < ids.length; i++) {
 
        const element = document.getElementById(ids[i]);
 
        if (element && element.value !== undefined) {

            return String(element.value).trim();

        }

    }
 
    return "";

}
 
// Display validation errors

function showMessage(message) {
 
    if (typeof alert === "function") {

        alert(message);

    }

}
 
// Login function

function login() {
 
    const username = getValue([

        "username"
    ]);
 
    const password = getValue([

        "password"

    ]);
 
    // Validate empty fields

    if (username === "" || password === "") {
 
        showMessage("All fields are required");

        return;

    }
 
    // Validate username

    if (!/^[a-zA-Z0-9]+$/.test(username)) {
 
        showMessage(
            "Username should not contain special characters"
        );

        return;

    }
 
    // Expected Day 21 login console output

    console.log(

        "Login clicked. Username: " + username +

        ", Password: " + password

    );

}
 
// Registration function

function register() {
 
    const fullName = getValue([

        "fullName",

        "name",

        "registerName",

        "registerFullName"

    ]);
 
    const email = getValue([

        "email",

        "registerEmail"

    ]);
 
    const username = getValue(["username"]);
 
    const password = getValue(["password"]);
 
    const role = getValue(["role"]);
 
    const contactNumber = getValue(["contactNumber"]);
 
    // Validate mandatory fields

    if (fullName === "" ||email === "" ||username === "" ||password === "" ) {
        showMessage("All fields are mandatory");
        return;
    }
 
    // Validate username

    const usernamePattern = /^[a-zA-Z0-9]+$/;
 
    if (!usernamePattern.test(username)) {
 
        showMessage("Username should not contain special characters"
        );
        return;
    }
 
    // Validate password

    const passwordPattern =

        /^(?=.*[A-Z])(?=.*[0-9]).{8,}$/;
 
    if (!passwordPattern.test(password)) {
 
        showMessage(

            "Password must contain at least 8 characters, " +

            "one capital letter and one number"

        );

        return;

    }
 
    // Validate email

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
 
    if (!emailPattern.test(email)) {
        showMessage("Please enter a valid email address");
        return;
    }
 
    // Validate role if provided

    if (role !== "" &&role !== "STUDENT" &&role !== "TEACHER" ) {
        showMessage("Please select a valid role");
        return;
    }
 
    // Validate contact number if provided

    if (contactNumber !== "" && !/^[0-9]{10}$/.test(contactNumber))
         { showMessage("Contact number must contain exactly 10 digits");
            return;
        }
 
    // Expected Day 21 registration console output

    console.log(
        "Register clicked. Name: " + fullName +
        ", Email: " + email +
        ", Username: " + username +
        ", Password: " + password
    );
 
    // Display success message in browser

    if (typeof document !== "undefined") {
        const successMessage =
            document.getElementById("successMessage");
        if (successMessage) {
            successMessage.textContent ="User successfully registered";
        }
    }

}
 
// Export functions for automated tests

if (typeof module !== "undefined" && module.exports) {
 
    module.exports = {
        login,
        register
    };

}
 