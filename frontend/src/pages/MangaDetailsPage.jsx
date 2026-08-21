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

    const [recommendationsLoading, setRecommendationsLoading] = useState(true);
    const [semanticRecommendationsLoading, setSemanticRecommendationsLoading] = useState(true);


    // --- Load manga details ---

    useEffect(() => {

        async function loadManga() {

            setManga(null);

            const mangaData = await getMangaById(id);

            // Load details simultaneously

            const [
                authorData,
                genreData,
                themeData,
                demographicData,
                serialisationData
            ] = await Promise.all([ // simultaneous loading!
                getMangaAuthors(id),
                getMangaGenres(id),
                getMangaThemes(id),
                getMangaDemographics(id),
                getMangaSerialisation(id),
            ]);

            setManga(mangaData);

            setAuthors(authorData);
            setGenres(genreData);
            setThemes(themeData);
            setDemographics(demographicData);
            setSerialisation(serialisationData);

            // recommendations can load last. Load metadata and semantic recs simultaneously

            const [
                recommendationData,
                semanticRecommendationData
            ] = await Promise.all([
                getMangaRecommendations(id),
                getMangaSemanticRecommendations(id)
            ]);

            setRecommendations(recommendationData);

            // Loading message
            setRecommendationsLoading(false);

            setSemanticRecommendations(semanticRecommendationData);

            // Loading message
            setSemanticRecommendationsLoading(false);


            // console.log("Recommendations:", recommendationData); // debug
            // console.log("Semantic Recommendations:", semanticRecommendationData); // debug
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

        <div className="page">

            <TopBar title={manga.title}/> {/*ok i kinda love React now*/}

            <div className="details-section">

                <div className="text-sidebar">
                    <div className="major-minor-details-container">
                        <div className="major-details-section">
                            <h3>ENG: {manga.titleEnglish}</h3>
                            <h3>JAP: {manga.titleJapanese}</h3>
                            <p>By <strong> {authorNames}</strong></p>
                            <p>Released <strong> {manga.startDate}</strong></p>
                            <p>Rated <strong> {manga.score}</strong> by <strong>{manga.scoredBy}</strong> people</p>
                        </div>

                        <div className="minor-details-section">

                            <p>Serialisation:<strong> {serialisationName}</strong></p>

                            {/*<p>*/}
                            {/*    <strong>Genre(s):</strong>{" "}*/}
                            {/*    {genreLinks.map((link, index) => (*/}
                            {/*        <span key={index}>*/}
                            {/*            {link}*/}
                            {/*            {index < genreLinks.length - 1 && ", "}*/}
                            {/*        </span>*/}
                            {/*    ))}*/}
                            {/*</p>*/}

                            <p>Length:<strong> {manga.volumes} volumes</strong> and <strong>{manga.chapters} chapters</strong>
                            </p>

                            <p>Status:<strong> {manga.status}</strong></p>

                            <p>Genre(s):<strong> {genreNames}</strong></p>

                            <p>Theme(s):<strong> {themeNames}</strong></p>

                            <p>Demographic(s):<strong> {demographicNames}</strong></p>

                        </div>
                    </div>

                    <div className="synopsis-section">

                        <p>{manga.synopsis}</p>

                        <p>{manga.background ?? ""}</p>
                    </div>
                </div>

                <div className="manga-image">
                    <img src={manga.mainPicture} alt={manga.title}/>
                </div>

            </div>


            <div className="recommendations-section">
                <h2>Similar works</h2>

                <div className="metadata-recommendations">
                    <h3>Metadata recommendations</h3>
                    {recommendationsLoading // if recommendations are still loading, display loading message
                        ? <p>Finding recommendations...</p>
                        : <RecommendationList
                            recommendations={recommendations}
                        />
                    } {/*pass list of mangas into RecommendationList*/}
                </div>

                <div className="semantic-recommendations">
                    <h3>Semantic search recommendations</h3>
                    {semanticRecommendationsLoading
                        ? <p>Analysing synopsis similarity...</p>
                        :
                        <SemanticRecommendationList
                            recommendations={semanticRecommendations}
                        />
                    }
                </div>

            </div>
        </div>

    )
        ;
}

export default MangaDetailsPage;
