// Member 5 - Venue Details

const detailSection = document.querySelector("#details");

if (detailSection) {

    // Gallery data
    const galleryImages = [
        { label: "Main Venue", colour: "#b9c9bd" },
        { label: "Interior", colour: "#b8c7d9" },
        { label: "Stage", colour: "#d9c5ad" },
        { label: "Dining Area", colour: "#c9bad9" }
    ];

    const mainImage = detailSection.querySelector(".main-image");
    const thumbnailContainer = detailSection.querySelector(".small-images");

    // Display the selected gallery image
    function showImage(index) {
        const selectedImage = galleryImages[index];

        mainImage.textContent = selectedImage.label;
        mainImage.style.backgroundColor = selectedImage.colour;

        thumbnailContainer.querySelectorAll(".small-image").forEach(
            (thumbnail, thumbnailIndex) => {
                const isActive = thumbnailIndex === index;

                thumbnail.classList.toggle("active", isActive);
                thumbnail.setAttribute("aria-pressed", String(isActive));
            }
        );
    }

    // Create thumbnails dynamically
    thumbnailContainer.textContent = "";

    galleryImages.forEach((image, index) => {
        const thumbnail = document.createElement("button");

        thumbnail.type = "button";
        thumbnail.className = "small-image";
        thumbnail.textContent = image.label;
        thumbnail.style.backgroundColor = image.colour;
        thumbnail.setAttribute("aria-label", `Show ${image.label}`);
        thumbnail.setAttribute("aria-pressed", "false");

        thumbnail.addEventListener("click", () => {
            showImage(index);
        });

        thumbnailContainer.appendChild(thumbnail);
    });

    showImage(0);

    // Price calculator
    const priceElement = detailSection.querySelector(".detail-price");
    const pricePerHour = Number(
        priceElement.textContent.replace(/[^\d]/g, "")
    );

    const calculator = document.createElement("div");
    calculator.className = "price-calculator";

    const heading = document.createElement("h3");
    heading.textContent = "Price Calculator";

    const label = document.createElement("label");
    label.textContent = "Number of hours";
    label.htmlFor = "booking-hours";

    const hoursInput = document.createElement("input");
    hoursInput.type = "number";
    hoursInput.id = "booking-hours";
    hoursInput.min = "1";
    hoursInput.step = "1";
    hoursInput.value = "1";

    const totalDisplay = document.createElement("p");
    totalDisplay.className = "calculator-total";
    totalDisplay.setAttribute("aria-live", "polite");

    function updateTotal() {
        const hours = Number(hoursInput.value);

        if (!Number.isInteger(hours) || hours < 1) {
            totalDisplay.textContent = "Enter at least 1 hour.";
            return;
        }

        const total = hours * pricePerHour;

        totalDisplay.textContent =
            "Total: ₹" + total.toLocaleString("en-IN");
    }

    hoursInput.addEventListener("input", updateTotal);

    calculator.append(
        heading,
        label,
        hoursInput,
        totalDisplay
    );

    detailSection.querySelector(".detail-info").appendChild(calculator);

    updateTotal();
}
