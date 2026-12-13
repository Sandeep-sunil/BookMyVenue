const menuToggle = document.querySelector("#menu-toggle");
const sidebar = document.querySelector(".sidebar");

if (menuToggle && sidebar) {
    menuToggle.addEventListener("click", () => {
        sidebar.classList.toggle("open");

        const isOpen = sidebar.classList.contains("open");

        menuToggle.setAttribute("aria-expanded", String(isOpen));
        menuToggle.setAttribute(
            "aria-label",
            isOpen ? "Close menu" : "Open menu"
        );
    });
}

// Filter chips
const chips = document.querySelectorAll(".chip");
const filterStatus = document.querySelector("#filter-status");

chips.forEach((chip) => {
    chip.addEventListener("click", (event) => {
        event.preventDefault();

        chips.forEach((item) => item.classList.remove("active"));
        chip.classList.add("active");

        const category = chip.textContent.trim();

        if (filterStatus) {
            filterStatus.textContent = category === "All"
                ? "Showing: All venues"
                : `Showing: ${category} venues`;
        }
    });
});