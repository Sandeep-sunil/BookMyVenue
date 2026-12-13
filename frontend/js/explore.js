
const API_URL = "http://localhost:8080/venues";

const venueContainer = document.getElementById("venue-container");
const statusMessage = document.getElementById("explore-status");

async function loadVenues() {
    statusMessage.textContent = "Loading venues...";

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch venues");
        }

        const venues = await response.json();

        displayVenues(venues);

        statusMessage.textContent =
            `${venues.length} venues found`;

    } catch (error) {
        console.error(error);
        statusMessage.textContent =
            "Unable to load venues. Please try again.";
    }
}

function displayVenues(venues) {

    venueContainer.innerHTML = "";

    venues.forEach((venue) => {

        const card = document.createElement("div");
        card.className = "venue-card";

        const info = document.createElement("div");
        info.className = "venue-info";

        const name = document.createElement("h3");
        name.textContent = venue.name;

        const city = document.createElement("p");
        city.textContent = venue.city;

        const capacity = document.createElement("p");
        capacity.textContent =
            `Capacity: ${venue.capacity} people`;

        const price = document.createElement("p");
        price.textContent =
            `₹${venue.pricePerHour.toLocaleString("en-IN")} / hour`;

        const facilities = document.createElement("p");
        facilities.textContent = venue.facilities;

        const button = document.createElement("button");
        button.textContent = "View Venue";

        button.addEventListener("click", () => {
            window.location.href = `venue.html?id=${venue.id}`;
        });

        button.addEventListener("click", () => {
            statusMessage.textContent =
                `Selected: ${venue.name} (ID: ${venue.id})`;
        });

        info.appendChild(name);
        info.appendChild(city);
        info.appendChild(capacity);
        info.appendChild(price);
        info.appendChild(facilities);
        info.appendChild(button);

        card.appendChild(info);

        venueContainer.appendChild(card);
    });
}

loadVenues();
