// 1: html elements

const form = document.querySelector("#venue-form");
const cityInput = document.querySelector("#city");
const categoryInput = document.querySelector("#category");
const dateInput = document.querySelector("#date");
const guestsInput = document.querySelector("#guests");
const cityError = document.querySelector("#city-error");
const categoryError = document.querySelector("#category-error");
const dateError = document.querySelector("#date-error");
const guestsError = document.querySelector("#guests-error");
const result = document.querySelector("#search-result");


// 2

function getTodayDate() {
    const today = new Date();
    const year = today.getFullYear();
    const month = String(today.getMonth() + 1).padStart(2, "0");
    const day = String(today.getDate()).padStart(2, "0");
    return `${year}-${month}-${day}`;
}
// 3: list
form.addEventListener("submit", function(event) {

    event.preventDefault();

    // Clear old errors
    cityError.textContent = "";
    categoryError.textContent = "";
    dateError.textContent = "";
    guestsError.textContent = "";
    result.textContent = "";
    cityInput.classList.remove("invalid");
    categoryInput.classList.remove("invalid");
    dateInput.classList.remove("invalid");
    guestsInput.classList.remove("invalid");
    // Get input values
    const city = cityInput.value.trim();
    const category = categoryInput.value;
    const date = dateInput.value;
    const guests = Number(guestsInput.value);


    // Store invalid fields
    const invalidFields = [];

    //  4: validate city

    if (city.length < 2) {
        cityError.textContent =
            "City must contain at least 2 characters.";
        cityInput.classList.add("invalid");
        invalidFields.push(cityInput);
    }

    //  5: validate category

    if (category === "") {
        categoryError.textContent =
            "Please select a venue category.";
        categoryInput.classList.add("invalid");
        invalidFields.push(categoryInput)
    }

    //  6: validate daata
    if (date === "") {
        dateError.textContent =
            "Please select an event date.";
        dateInput.classList.add("invalid");
        invalidFields.push(dateInput);
    }
    else if (date < getTodayDate()) {
        dateError.textContent =
            "Event date cannot be in the past.";

        dateInput.classList.add("invalid");
        invalidFields.push(dateInput);

    }

    if (
        !Number.isInteger(guests) ||
        guests < 1 ||
        guests > 10000
    ) {
        guestsError.textContent =
            "Guests must be a whole number between 1 and 10000.";
        guestsInput.classList.add("invalid");
        invalidFields.push(guestsInput);
    }

    if (invalidFields.length > 0) {
        invalidFields[0].focus();
        return;
    }

    const categoryName =
        categoryInput.options[categoryInput.selectedIndex].text;
    result.textContent =
        `Searching ${categoryName}s in ${city} for ${guests} guests on ${date}.`;
    console.log("Search successful!");

});