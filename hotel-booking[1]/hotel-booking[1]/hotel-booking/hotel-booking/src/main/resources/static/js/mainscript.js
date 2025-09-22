// mainscript.js

document.addEventListener("DOMContentLoaded", () => {
    console.log("✅ Hotel Booking System frontend loaded!");

    // Highlight active navigation link
    const navLinks = document.querySelectorAll(".navlist li a");
    navLinks.forEach(link => {
        link.addEventListener("click", function () {
            navLinks.forEach(l => l.classList.remove("active"));
            this.classList.add("active");
        });
    });

    // Smooth scroll for internal links (if you add #anchors later)
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener("click", function (e) {
            e.preventDefault();
            document.querySelector(this.getAttribute("href"))
                ?.scrollIntoView({ behavior: "smooth" });
        });
    });

    // Animate "Book Now" button
    const bookNowBtn = document.querySelector(".book-now");
    if (bookNowBtn) {
        bookNowBtn.addEventListener("mouseover", () => {
            bookNowBtn.style.transform = "scale(1.1)";
            bookNowBtn.style.transition = "transform 0.3s ease-in-out";
        });

        bookNowBtn.addEventListener("mouseout", () => {
            bookNowBtn.style.transform = "scale(1)";
        });

        bookNowBtn.addEventListener("click", () => {
            alert("📅 Redirecting to available rooms...");
        });
    }
});
