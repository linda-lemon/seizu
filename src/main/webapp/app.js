let currentPage = 1;
let pageSize = 20;

console.log("app.js loaded")

window.onload = async function () {
    await loadGenres();
};

// --- API LOADERS ---

async function loadGenres() {
    const response = await fetch("http://localhost:8080/MangaProject/api/genres");
    const genres = await response.json();

    const select = document.getElementById("genreSelect");

    genres.forEach(g => {
        const option = document.createElement("option");
        option.value = g.genreId;
        option.textContent = g.name;
        select.appendChild(option);
    });
}

// --- SEARCH LOGIC ---

async function searchManga() {
    currentPage = 1;
    await loadResults();
}

async function loadResults() {

    const params = new URLSearchParams();

    // Get user input
    const query = document.getElementById("searchBox").value;
    const author = document.getElementById("authorInput").value;
    const match = document.getElementById("matchMode").value;

    // Get all selected genres
    const genreSelect = document.getElementById("genreSelect");

    const selectedGenres = Array.from(genreSelect.selectedOptions)
        .map(option => option.value);

    // Build query parameters
    if (query) {
        params.append("q", query);
    }

    if (author) {
        params.append("author", author);
    }

    selectedGenres.forEach(id => {
        params.append("genre", id);
    });

    params.append("page", currentPage);
    params.append("pageSize", pageSize);
    params.append("match", match);

    const url = `http://localhost:8080/MangaProject/api/manga?${params}`;

    console.log(url);   // Useful for debugging

    const response = await fetch(url); // connect to backend API
    const data = await response.json(); // wait to receive data

    render(data); // then display data
}

//render HTML
function render(data) {

    const container = document.getElementById("results");
    container.innerHTML = "";

    data.forEach(m => { // loop through retrieved data

        const card = document.createElement("div"); // create HTML dynamically
        card.className = "card";

        //insert HTML here
        card.innerHTML = ` 
      <h3> <a href="manga.html?id=${m.mangaId}">  ${m.title} </a></h3>
      <p>${m.titleEnglish ?? ""}</p>
      <p>${m.titleJapanese ?? ""}</p>
      <img src="${m.mainPicture}" width="100" alt="Cover of ${m.title}">
      <p>Released ${m.startDate}</p>
    `;

        container.appendChild(card); //
    });

    document.getElementById("pageInfo").innerText =
        `Page ${currentPage}`;
}

// --- for pagination ---

function nextPage() {
    currentPage++;
    loadResults();
}

function prevPage() {
    if (currentPage > 1) {
        currentPage--;
        loadResults();
    }
}