import {API_BASE_URL} from "../config.js";
/*
Handles communication with the backend API.

Connects to the Servlets and passes on data to SearchPage - much like how the DAOs connect the database to the Servlets!
Written in JS because it doesn't explicitly create fronted components (HTML), so doesn't
need React functionality.
 */
const MANGA_URL = `${API_BASE_URL}/manga`

// "export" means that other files are allowed to use this function
// Similar to the "public" scope identifier in Java

/*
Handles communication with the backend API.

Connects React components to the backend servlet API.
*/
export async function fetchManga({
                                     page,
                                     query,
                                     genres,
                                     demographics,
                                     matchMode
                                 }) {

    const params = new URLSearchParams();


    // Search title
    if (query) {
        params.append("q", query);
    }


    // Genres
    (genres ?? []).forEach(id => {
        params.append("genre", id);
    });


    // Demographics
    (demographics ?? []).forEach(id => {
        params.append("demographic", id);
    });


    // Pagination
    params.append("page", page);
    params.append("pageSize", 21);


    // Match mode
    params.append("match", matchMode);


    const response = await fetch(
        `${MANGA_URL}?${params}`
    );


    return await response.json(); // Parse JSON to JS objects
}

export async function getMangaById(id) {
    return fetchJson(`${MANGA_URL}/${id}`);
}
export async function getMangaGenres(id) {
    return fetchJson(`${MANGA_URL}/${id}/genres`);
}
export async function getMangaAuthors(id) {
    return fetchJson(`${MANGA_URL}/${id}/authors`);
}
export async function getMangaThemes(id) {
    return fetchJson(`${MANGA_URL}/${id}/themes`);
}
export async function getMangaDemographics(id) {
    return fetchJson(`${MANGA_URL}/${id}/demographics`);
}
export async function getMangaSerialisation(id) {
    return fetchJson(`${MANGA_URL}/${id}/serialisation`);
}
export async function getMangaRecommendations(id) {
    return fetchJson(`${MANGA_URL}/${id}/recommendations`);
}
export async function getMangaSemanticRecommendations(id) {
    return fetchJson(`${MANGA_URL}/${id}/semantic-recommendations`);
}

// helper classes

async function fetchJson(url) {

    const response = await fetch(url);

    if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
    }

    return await response.json();
}