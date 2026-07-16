import {API_BASE_URL} from "../config.js";

const AUTHOR_URL = `${API_BASE_URL}/authors`

export async function getAuthors() {

    const response = await fetch(AUTHOR_URL);

    return response.json();

}

export async function getAuthorById(id) {

}
