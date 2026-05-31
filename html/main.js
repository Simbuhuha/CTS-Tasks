
// =======================================================
// TASK 1: BASICS & SETUP
// =======================================================

console.log("Welcome to the Community Portal");

window.onload = function () {

    alert("Page Fully Loaded");

    loadPreference();
};

// =======================================================
// TASK 2: DATA TYPES & OPERATORS
// =======================================================

const eventName = "Music Night";

const eventDate = "2026-06-10";

let availableSeats = 50;

console.log(
    `Event: ${eventName} | Date: ${eventDate}`
);

availableSeats--;

console.log(
    "Remaining Seats:",
    availableSeats
);

// =======================================================
// TASK 5: OBJECTS & PROTOTYPES
// =======================================================

class Event {

    constructor(name, category, seats, date) {

        this.name = name;

        this.category = category;

        this.seats = seats;

        this.date = date;
    }
}

Event.prototype.checkAvailability = function () {

    return this.seats > 0
        ? "Seats Available"
        : "House Full";
};

// =======================================================
// TASK 6: ARRAYS & METHODS
// =======================================================

const events = [

    new Event(
        "Music Night",
        "Music",
        10,
        "2026-06-10"
    ),

    new Event(
        "Baking Workshop",
        "Workshop",
        20,
        "2026-07-15"
    ),

    new Event(
        "Football Match",
        "Sports",
        15,
        "2026-08-01"
    )
];

// Push
events.push(
    new Event(
        "Dance Show",
        "Music",
        25,
        "2026-09-01"
    )
);

// Filter
const musicEvents =
    events.filter(
        event => event.category === "Music"
    );

console.log(musicEvents);

// Map
const displayCards =
    events.map(
        event => `Workshop on ${event.name}`
    );

console.log(displayCards);

// =======================================================
// TASK 4: FUNCTIONS & CLOSURES
// =======================================================

function addEvent(event) {

    events.push(event);
}

function registerUser(eventName) {

    try {

        const event =
            events.find(
                e => e.name === eventName
            );

        if (!event) {

            throw new Error("Event Not Found");
        }

        if (event.seats <= 0) {

            throw new Error("No Seats Available");
        }

        event.seats--;

        renderEvents();

        document.getElementById(
            "outputMessage"
        ).innerHTML =
            "Registration Successful";

    }

    catch (error) {

        console.error(error.message);
    }
}

function filterEventsByCategory(
    category,
    callback
) {

    const filtered =
        events.filter(
            event =>
                category === "all"
                    ? true
                    : event.category === category
        );

    callback(filtered);
}

// Closure
function registrationTracker() {

    let total = 0;

    return function () {

        total++;

        return total;
    };
}

const musicRegistration =
    registrationTracker();

console.log(
    musicRegistration()
);

// =======================================================
// TASK 3: CONDITIONALS & LOOPS
// =======================================================

function getUpcomingEvents() {

    const today = new Date();

    events.forEach(event => {

        const eventDate =
            new Date(event.date);

        if (
            eventDate > today &&
            event.seats > 0
        ) {

            console.log(
                `${event.name} available`
            );
        }

        else {

            console.log(
                `${event.name} hidden`
            );
        }
    });
}

getUpcomingEvents();

// =======================================================
// TASK 7: DOM MANIPULATION
// =======================================================

const eventsContainer =
    document.querySelector(
        "#eventsContainer"
    );

function renderEvents(
    eventList = events
) {

    eventsContainer.innerHTML = "";

    eventList.forEach(event => {

        const card =
            document.createElement("div");

        card.classList.add("eventCard");

        card.innerHTML = `

            <h3>${event.name}</h3>

            <p>Category: ${event.category}</p>

            <p>Seats: ${event.seats}</p>

            <p>${event.checkAvailability()}</p>

            <button onclick="registerUser('${event.name}')">
                Register
            </button>

        `;

        eventsContainer.appendChild(card);
    });
}

renderEvents();

// =======================================================
// TASK 8: EVENT HANDLING
// =======================================================

document
    .querySelector("#categoryFilter")
    .onchange = function () {

        filterEventsByCategory(
            this.value,
            renderEvents
        );
    };

document
    .querySelector("#searchBox")
    .addEventListener(
        "keydown",
        function () {

            const keyword =
                this.value.toLowerCase();

            const filtered =
                events.filter(event =>
                    event.name
                        .toLowerCase()
                        .includes(keyword)
                );

            renderEvents(filtered);
        }
    );

// =======================================================
// TASK 6: PHONE VALIDATION
// =======================================================

function validatePhone() {

    const phone =
        document.getElementById("phone").value;

    if (
        phone.length !== 10 ||
        isNaN(phone)
    ) {

        document.getElementById(
            "phoneError"
        ).innerText =
            "Invalid Phone Number";
    }

    else {

        document.getElementById(
            "phoneError"
        ).innerText = "";
    }
}

// =======================================================
// TASK 6: EVENT FEE
// =======================================================

function showFee() {

    const event =
        document.getElementById("eventType").value;

    let fee = "";

    if (event === "Music") {

        fee = "Fee: ₹500";
    }

    else if (event === "Workshop") {

        fee = "Fee: ₹300";
    }

    else if (event === "Sports") {

        fee = "Fee: ₹400";
    }

    document.getElementById(
        "feeDisplay"
    ).innerHTML = fee;
}

// =======================================================
// TASK 6: IMAGE DOUBLE CLICK
// =======================================================

function enlargeImage(img) {

    img.style.transform = "scale(1.2)";
}

// =======================================================
// TASK 6: CHARACTER COUNT
// =======================================================

function countCharacters() {

    const text =
        document.getElementById("feedback").value;

    document.getElementById(
        "charCount"
    ).innerHTML =
        `Characters: ${text.length}`;
}

// =======================================================
// TASK 7: VIDEO READY
// =======================================================

function videoReady() {

    document.getElementById(
        "videoStatus"
    ).innerHTML =
        "Video Ready To Play";
}

// =======================================================
// TASK 7: BEFORE UNLOAD
// =======================================================

window.onbeforeunload = function () {

    return "Form not submitted";
};

// =======================================================
// TASK 8: LOCAL STORAGE
// =======================================================

function savePreference() {

    const selectedEvent =
        document.getElementById("eventType").value;

    localStorage.setItem(
        "preferredEvent",
        selectedEvent
    );

    sessionStorage.setItem(
        "sessionEvent",
        selectedEvent
    );
}

function loadPreference() {

    const saved =
        localStorage.getItem(
            "preferredEvent"
        );

    if (saved) {

        document.getElementById(
            "eventType"
        ).value = saved;

        showFee();
    }
}

// =======================================================
// TASK 9: GEOLOCATION
// =======================================================

function findLocation() {

    navigator.geolocation.getCurrentPosition(

        position => {

            document.getElementById(
                "locationResult"
            ).innerHTML =

                `Latitude:
                ${position.coords.latitude}

                Longitude:
                ${position.coords.longitude}`;
        },

        error => {

            alert(
                "Location Access Denied"
            );
        },

        {
            enableHighAccuracy: true,
            timeout: 5000
        }
    );
}

// =======================================================
// TASK 9: FETCH API
// =======================================================

const loading =
    document.getElementById("loading");

loading.style.display = "block";

fetch(
    "https://jsonplaceholder.typicode.com/posts"
)

    .then(response => response.json())

    .then(data => {

        console.log(
            "Fetched Data:",
            data.slice(0, 2)
        );

        loading.style.display = "none";
    })

    .catch(error => {

        console.error(error);

        loading.style.display = "none";
    });

// Async Await
async function fetchEventsAsync() {

    try {

        loading.style.display = "block";

        const response =
            await fetch(
                "https://jsonplaceholder.typicode.com/posts"
            );

        const data =
            await response.json();

        console.log(data);
    }

    catch (error) {

        console.error(error);
    }

    finally {

        loading.style.display = "none";
    }
}

fetchEventsAsync();

// =======================================================
// TASK 10: MODERN JS
// =======================================================

const [firstEvent] = events;

const {
    name,
    category
} = firstEvent;

console.log(name, category);

const clonedEvents = [...events];

console.log(clonedEvents);

function greetUser(
    username = "Guest"
) {

    console.log(
        `Welcome ${username}`
    );
}

greetUser();

// =======================================================
// TASK 11: FORM HANDLING
// =======================================================

const form =
    document.getElementById(
        "registrationForm"
    );

form.addEventListener(
    "submit",
    function (event) {

        event.preventDefault();

        console.log(
            "Form Submission Started"
        );

        const username =
            form.elements.username.value;

        const email =
            form.elements.email.value;

        const selectedEvent =
            form.elements.selectedEvent.value;

        let valid = true;

        document.getElementById(
            "nameError"
        ).innerText = "";

        document.getElementById(
            "emailError"
        ).innerText = "";

        document.getElementById(
            "eventError"
        ).innerText = "";

        if (username === "") {

            document.getElementById(
                "nameError"
            ).innerText =
                "Name Required";

            valid = false;
        }

        if (email === "") {

            document.getElementById(
                "emailError"
            ).innerText =
                "Email Required";

            valid = false;
        }

        if (selectedEvent === "") {

            document.getElementById(
                "eventError"
            ).innerText =
                "Select Event";

            valid = false;
        }

        if (!valid) return;

        submitRegistration({
            username,
            email,
            selectedEvent
        });
    }
);

// =======================================================
// TASK 12: AJAX & FETCH POST
// =======================================================

function submitRegistration(data) {

    console.log(
        "Sending Payload:",
        data
    );

    setTimeout(async () => {

        try {

            const response =
                await fetch(
                    "https://jsonplaceholder.typicode.com/posts",
                    {
                        method: "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body:
                            JSON.stringify(data)
                    }
                );

            const result =
                await response.json();

            console.log(result);

            alert(
                "Registration Successful"
            );
        }

        catch (error) {

            console.error(error);

            alert(
                "Registration Failed"
            );
        }

    }, 2000);
}

// =======================================================
// TASK 13: DEBUGGING
// =======================================================

console.log(
    "Debugging Started"
);

console.log(
    "Events:",
    events
);

debugger;

// =======================================================
// TASK 14: JQUERY
// =======================================================

$("#registerBtn").click(function () {

    console.log(
        "jQuery Register Click"
    );
});

$(".eventCard").fadeIn(1000);

setTimeout(() => {

    $(".eventCard").fadeOut(1000);

    setTimeout(() => {

        $(".eventCard").fadeIn(1000);

    }, 1000);

}, 2000);

console.log(
    "React/Vue provide reusable components and better state management."
);
