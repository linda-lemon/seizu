import {useEffect, useState} from "react"; // Hook? useState stores data that can change
// import { useSearchParams } from "react-router-dom";

import SearchBar from "../components/SearchBar.jsx";
import SearchFilters from "../components/SearchFilters.jsx";
import MangaList from "../components/MangaList.jsx";
import Pagination from "../components/Pagination.jsx";

// API connection
import {fetchManga} from "../api/mangaApi.js";
import {getGenres} from "../api/genreApi.js";
import {getDemographics} from "../api/demographicApi.js";
import TopBar from "../components/TopBar.jsx";


function SearchPage() {

    // const [searchParams] = useSearchParams();

    const [mangas, setMangas] = useState([]); //const mangas, setMangas() changes the constant

    const [query, setQuery] = useState(""); // search bar

    // filter states
    const [genres, setGenres] = useState([]);
    const [selectedGenres, setSelectedGenres] = useState([]);

    const [demographics, setDemographics] = useState([]);
    const [selectedDemographics, setSelectedDemographics] = useState([]);

    const [matchMode, setMatchMode] = useState("any"); // default state is match any

    const [currentPage, setCurrentPage] = useState(1); // default state is page 1

    // --- Load manga ---

    useEffect(() => {  //useEffect() means run this code after the component appears on screen

        async function loadManga() {

            const data = await fetchManga({
                page: currentPage,
                query,
                genres: selectedGenres,
                demographics: selectedDemographics,
                matchMode

            });

            setMangas(data);

        }

        loadManga();

    }, [
        currentPage,
        query,
        selectedGenres,
        selectedDemographics,
        matchMode
    ]); //reload every time any of these parameters change

    // --- Load genres ---

    useEffect(() => {

        async function loadGenres() {

            const data = await getGenres();
            setGenres(data);
        }

        loadGenres();
    }, []);

    // --- Load demographics ---

    useEffect(() => {

        async function loadDemographics() {

            const data = await getDemographics();
            setDemographics(data);

        }

        loadDemographics();
    }, []);

    // // --- redirect from details page selection
    // useEffect(() => {
    //
    //     const genre = searchParams.get("genre");
    //
    //     if (genre) {
    //         setSelectedGenres([Number(genre)]);
    //     }
    //
    // }, [searchParams]);

    // --- HTML ---

    return (
        /*
          In React, HTML is written directly inside a JavaScript function - this is what the JSX syntax
          extension allows for. Unlike vanillaJS, where we had to define the component in index.html first
          and then append HTML dynamically in JS, we can directly create the component inside JavaScript;
          There is no need for an HTML file anymore.

          A React component is simply a JavaScript function that returns JSX.
          */
        <div className="page">

            <TopBar title="Welcome to MangaSearch!"/>

            <div className="layout">
                <div className="sidebar">

                    <h2>Filters</h2>

                    {/*---search bar ---*/}

                    <SearchBar
                        query={query}
                        setQuery={setQuery}
                    />


                    {/*--- search filters ---*/}

                    <SearchFilters

                        demographics={demographics}
                        selectedDemographics={selectedDemographics}
                        setSelectedDemographics={setSelectedDemographics}

                        genres={genres}
                        selectedGenres={selectedGenres}
                        setSelectedGenres={setSelectedGenres}

                        matchMode={matchMode}
                        setMatchMode={setMatchMode}
                        setCurrentPage={setCurrentPage}
                    />
                </div>

                <div className="main">

                    {/*--- manga list grid ---*/}
                    <MangaList mangas={mangas}/>

                    {/*--- pagination ---*/}
                    <Pagination
                        currentPage={currentPage}
                        setCurrentPage={setCurrentPage}/>

                </div>

            </div>

        </div>


    )
        ;

}

export default SearchPage;