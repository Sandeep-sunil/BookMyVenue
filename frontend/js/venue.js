
// Get the venue ID from the URL
const params = new URLSearchParams(window.location.search);

const venueId = params.get("id");

// HTML elements
const statusMessage = document.getElementById("detail-status");
const detailsSection = document.getElementById("venue-details");

// Load venue details
async function loadVenueDetails() {

    if (!venueId || !/^\d+$/.test(venueId)) {
        showNotFound();
        return;
    }

    try {

        statusMessage.textContent = "Loading venue details...";

        const response = await fetch(
            `${API_BASE_URL}/venues/${encodeURIComponent(venueId)}`
        );

        // Handle 404
        if (response.status === 404) {
            showNotFound();
            return;
        }

        if (!response.ok) {
            throw new Error("Unable to load venue");
        }

        const venue = await response.json();

        // Display venue information
        document.getElementById("venue-name").textContent =
            venue.name;

        document.getElementById("venue-city").textContent =
            venue.city;

        document.getElementById("venue-capacity").textContent =
            venue.capacity;

        document.getElementById("venue-price").textContent =
            Number(venue.pricePerHour).toLocaleString("en-IN");

        document.getElementById("venue-facilities").textContent =
            venue.facilities || "Not specified";

        // Show details
        detailsSection.hidden = false;
        statusMessage.textContent = "";

    } catch (error) {

        console.error("Error:", error);

        statusMessage.textContent =
            "Unable to load venue details. Please try again.";

    }
}

// Display friendly 404 message
function showNotFound() {

    detailsSection.hidden = true;

    statusMessage.textContent =
        "Venue not found. Please select another venue.";

}

// Start
loadVenueDetails();
