import {API_BASE_URL} from "../config.js";

const DEMOGRAPHIC_URL = `${API_BASE_URL}/demographics`

export async function getDemographics() {

    const response = await fetch(DEMOGRAPHIC_URL);

    return response.json();

}