
// BookMyVenue - Member 3
// Favourite functionality

const favouriteButtons = document.querySelectorAll(
    ".favourite-btn"
);

const favouriteCount = document.getElementById(
    "favourite-count"
);

let totalFavourites = 0;

favouriteButtons.forEach((button) => {

    button.addEventListener("click", () => {

        // Toggle favourite state
        const isFavourite =
            button.getAttribute("aria-pressed") === "true";

        // Update accessibility state
        button.setAttribute(
            "aria-pressed",
            String(!isFavourite)
        );

        // Toggle active class
        button.classList.toggle("active", !isFavourite);

        // Change heart symbol
        button.textContent = isFavourite ? "♡" : "♥";

        // Update accessible label
        const venueName = button
            .closest(".venue-card")
            .querySelector("h3").textContent;

        button.setAttribute(
            "aria-label",
            `${isFavourite ? "Add" : "Remove"} ${venueName} ${isFavourite ? "to" : "from"} favourites`
        );

        // Update counter
        totalFavourites += isFavourite ? -1 : 1;

        favouriteCount.textContent = totalFavourites;

    });

});
