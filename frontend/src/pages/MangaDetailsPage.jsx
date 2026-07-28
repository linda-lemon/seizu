import {useEffect, useState} from "react";
import {useParams, useNavigate} from "react-router-dom";

import "../MangaDetailsPage.css";

import {
    getMangaById, getMangaGenres, getMangaAuthors, getMangaThemes,
    getMangaDemographics, getMangaSerialisation, getMangaRecommendations, getMangaSemanticRecommendations
} from "../api/mangaApi.js";
import RecommendationList from "../components/RecommendationList.jsx";
import TopBar from "../components/TopBar.jsx";
import SemanticRecommendationList from "../components/SemanticRecommendationList.jsx";

function MangaDetailsPage() {

    const {id} = useParams();

    const navigate = useNavigate();

    const [manga, setManga] = useState(null);
    const [authors, setAuthors] = useState([]);
    const [genres, setGenres] = useState([]);
    const [themes, setThemes] = useState([]);
    const [demographics, setDemographics] = useState([]);
    const [serialisation, setSerialisation] = useState([]);
    const [recommendations, setRecommendations] = useState([]);
    const [semanticRecommendations, setSemanticRecommendations] = useState([]);


    // --- Load manga details ---

    useEffect(() => {

        async function loadManga() {

            const mangaData = await getMangaById(id);

            const authorData = await getMangaAuthors(id);
            const genreData = await getMangaGenres(id);
            const themeData = await getMangaThemes(id);
            const demographicData = await getMangaDemographics(id);
            const serialisationData = await getMangaSerialisation(id);
            const recommendationData = await getMangaRecommendations(id);
            const semanticRecommendationData = await getMangaSemanticRecommendations(id);
            console.log("Recommendations:", recommendationData); // debug
            console.log("Semantic Recommendations:", semanticRecommendationData); // debug


            setManga(mangaData);

            setAuthors(authorData);
            setGenres(genreData);
            setThemes(themeData);
            setDemographics(demographicData);
            setSerialisation(serialisationData);
            setRecommendations(recommendationData);
            setSemanticRecommendations(semanticRecommendationData);
        }

        loadManga();

    }, [id]);

    useEffect(() => { // debug
        console.log(recommendations);
    }, [recommendations]);

    if (!manga) {
        return <p>Loading...</p>;
    }

    // --- Mapping ---
    const authorNames = authors
        .map(author =>
            `${author.firstName} ${author.lastName}`
        )
        .join(", ");

    const genreNames = genres
        .map(g => g.name)
        .join(", ");

    // TODO Add genre linking inside details page
    // const genreLinks = genres.map(g => (
    //     <Link
    //         key={g.genreId}
    //         to={`/?genre=${g.genreId}`}
    //     >
    //         {g.name}
    //     </Link>
    // ));


    const themeNames = themes
        .map(t => t.name)
        .join(", ");


    const demographicNames = demographics
        .map(d => d.name)
        .join(", ");


    const serialisationName = serialisation
        .map(s => s.name)
        .join(", ");

    return (

        <div>
            <div className="page">

                <TopBar title={manga.title}/> {/*ok i kinda love React now*/}

                <div className="details-section">

                    <div className="text-sidebar">
                        <h2>ENG: {manga.titleEnglish}</h2>
                        <h2>JAP: {manga.titleJapanese}</h2>

                        <p><strong>Author(s):</strong> {authorNames}</p>

                        <p><strong>Serialisation:</strong> {serialisationName}</p>

                        {/*<p>*/}
                        {/*    <strong>Genre(s):</strong>{" "}*/}
                        {/*    {genreLinks.map((link, index) => (*/}
                        {/*        <span key={index}>*/}
                        {/*            {link}*/}
                        {/*            {index < genreLinks.length - 1 && ", "}*/}
                        {/*        </span>*/}
                        {/*    ))}*/}
                        {/*</p>*/}

                        <p><strong>Genre(s):</strong> {genreNames}</p>

                        <p><strong>Theme(s):</strong> {themeNames}</p>

                        <p><strong>Demographic(s):</strong> {demographicNames}</p>

                        <p><strong>Score:</strong> {manga.score} by {manga.scoredBy} people</p>

                        <p><strong>Released:</strong> {manga.startDate}</p>

                        <p><strong>Status:</strong> {manga.status}</p>

                        <p><strong>Length:</strong> {manga.volumes} volumes and {manga.chapters} chapters </p>

                        <p><strong>Synopsis:</strong> {manga.synopsis}</p>

                        <p>{manga.background ?? ""}</p>

                    </div>

                    <div className="manga-image">
                        <img src={manga.mainPicture} alt={manga.title}/>
                    </div>

                </div>

            </div>

            <div className="recommendations-section">
                <h2>Similar works</h2>
                <h3>Metadata recommendation system</h3>
                <RecommendationList
                    recommendations={recommendations}/> {/*pass list of mangas into RecommendationList*/}

                <h3>Semantic recommendation system</h3>
                <SemanticRecommendationList
                    recommendations={semanticRecommendations}/>
            </div>

        </div>
    );
}

export default MangaDetailsPage;
