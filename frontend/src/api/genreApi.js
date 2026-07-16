import {API_BASE_URL} from "../config.js";

const GENRE_URL = `${API_BASE_URL}/genres`

export async function getGenres() {

    const response = await fetch(GENRE_URL);

    return response.json();

}