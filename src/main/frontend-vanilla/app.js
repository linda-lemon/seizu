let currentPage = 1;
let pageSize = 20;

console.log("app.js loaded")

window.onload = async function () {
    await loadGenres(); // when page is first displayed to user
    await loadDemographics();
};

// --- API LOADERS ---

async function loadGenres() {
    const res = await fetch("http://localhost:8080/MangaProject/api/genres") //genre endpoint
    const genres = await res.json(); // get json from endpoint

    const container = document.getElementById("genreContainer"); // HTML element to insert into

    genres.forEach(g => {
        const label = document.createElement("label");
        label.className = "checkbox-row"

        label.innerHTML = `
            <input type="checkbox" name = "genre" 
            value="${g.genreId}"> <!--value sent to backend-->
            <span>${g.name}</span> <!--displayed text-->
        `;

        container.appendChild(label);
    });
}

async function loadDemographics() {
    const res = await fetch("http://localhost:8080/MangaProject/api/demographics"); //demographic endpoint
    const data = await res.json();

    const container = document.getElementById("demographicContainer");

    data.forEach(d => {
        const label = document.createElement("label"); // const as name of genre won't change
        label.className = "checkbox-row"; // assign class name of label i.e. <label class="checkbox-row">

        label.innerHTML = `
            <input type="radio" name="demographic" 
            value="${d.demographicId}">
            ${d.name}
        `;

        container.appendChild(label);
    });
}

// --- SEARCH LOGIC ---

async function searchManga() { // the user has initiated a search
    currentPage = 1; // reset page to 1
    await loadResults();

    /* we separate searchManga() and loadResults because pagination later requires a call
    to loadResults() again for the next page, but not an entire new search with searchManga().
     */
}

async function loadResults() {

    const params = new URLSearchParams();

    // Get user input
    const query = document.getElementById("searchBox").value;
    const author = document.getElementById("authorInput").value;
    const match = document.getElementById("matchMode").value;

    // Get all selected genres
    const selectedGenres = Array.from(
        document.querySelectorAll("#genreContainer input:checked")
    ).map(cb => cb.value);

    // get all selected demographics
    const selectedDemographic =
        document.querySelector("#demographicContainer input:checked");

    // Build query parameters

    if (query) {
        params.append("q", query);
    }

    if (author) {
        params.append("author", author);
    }

    selectedGenres.forEach(id => params.append("genre", id));

    if (selectedDemographic) {
        params.append(
            "demographic",
            selectedDemographic.value
        );
    }

    params.append("match", match);

    params.append("page", currentPage);
    params.append("pageSize", pageSize);

    const url = `http://localhost:8080/MangaProject/api/manga?${params}`; // build URL

    console.log(url);   // debug

    const response = await fetch(url); // call API using URL
    const data = await response.json(); // receive JSON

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

        container.appendChild(card); // insert manga card into container (results grid)
    });

    document.getElementById("pageInfo").innerText =
        `Page ${currentPage}`; // insert page number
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