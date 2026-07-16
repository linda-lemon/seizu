console.log("manga.js loaded");
const params = new URLSearchParams(window.location.search);

const id = params.get("id");

loadManga(id);

// fetch manga
async function loadManga(id) {

    const [
        manga,
        authors,
        genres,
        themes,
        demographics,
        serialisation
    ] = await Promise.all([ // promise all means all fetch statements start simultaneously

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}`)
            .then(r => r.json()),

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}/authors`)
            .then(r => r.json()),

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}/genres`)
            .then(r => r.json()),

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}/themes`)
            .then(r => r.json()),

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}/demographics`)
            .then(r => r.json()),

        fetch(`http://localhost:8080/MangaProject/api/manga/${id}/serialisation`)
            .then(r => r.json())
    ]);

    renderManga(
        manga,
        authors,
        genres,
        themes,
        demographics,
        serialisation
    );


}

//display manga
function renderManga(manga, authors, genres, themes, demographics, serialisation) {

    console.log("renderManga called");

    const div = document.getElementById("manga");

    const authorNames = authors
        .map(a => `${a.firstName} ${a.lastName}`)
        .join(", ");

    const genreNames = genres
        .map(g => g.name)
        .join(", ");

    const themeNames = themes
        .map(t => t.name)
        .join(", ");

    console.log("demographics received");

    const demographicNames = demographics
        .map(d => d.name)
        .join(", ");

    console.log("demographicNames:", demographicNames);

    const serialisationName = serialisation
        .map(s => s.name)
        .join(", ");

    div.innerHTML = `
        <h1>${manga.title}</h1>

        <h2>${manga.titleEnglish ?? ""}</h2>

        <h3>${manga.titleJapanese ?? ""}</h3>

        <img src="${manga.mainPicture}" width="250" alt="Cover of manga">
        
        
        <p><strong>Author(s):</strong> ${authorNames}</p>
        
        <p><strong>Serialisation:</strong> ${serialisationName}</p>
        
        <p><strong>Genres:</strong> ${genreNames}</p>

        <p><strong>Score:</strong> ${manga.score} by ${manga.scoredBy} people</p>

        <p><strong>Status:</strong> ${manga.status}</p>

        <p><strong>Volumes:</strong> ${manga.volumes}</p>

        <p><strong>Chapters:</strong> ${manga.chapters}</p>

        <p><strong>Synopsis:</strong> ${manga.synopsis}</p>

        <p>${manga.background ?? ""}</p>
        
        <p><strong>Themes:</strong> ${themeNames}</p>
        
        <p><strong>Demographic(s):</strong> ${demographicNames}</p>
    `;
}