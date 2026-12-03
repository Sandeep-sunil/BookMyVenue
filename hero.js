const form = document.querySelector("#venue-form");
const cityInput = document.querySelector("#city");
const categoryInput = document.querySelector("#category");
const dateInput = document.querySelector("#date");
const guestsInput = document.querySelector("#guests");
const result = document.querySelector("#search-result");

// Listen for form submission
form.addEventListener("submit", function(event) {
    // Stop the page from reloading
    event.preventDefault();
    // Print values in console
    console.log("City:", cityInput.value);
    console.log("Category:", categoryInput.value);
    console.log("Date:", dateInput.value);
    console.log("Guests:", guestsInput.value);

});