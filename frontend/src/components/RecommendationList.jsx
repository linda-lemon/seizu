import MangaCard from "./MangaCard.jsx";
import "../RecommendationList.css";

function RecommendationList({recommendations}) {

    console.log("RecommendationList received:", recommendations);

    return (
        <div className="results">
            {recommendations
                .filter(rec => rec.manga != null) // prevent React from crashing due to empty recommendations
                .map(rec => ( // map recommendations list to a single recommendation (rec)
                    <div key={rec.manga.mangaId}>

                        <MangaCard
                            manga={rec.manga}
                        /> {/*reusing my MangaCard React component!*/}

                        <p>Match score: <b>{Math.round(rec.score)}%</b> {/*round score to nearest integer*/} </p>

                        <div className="recommendation-reason">

                            <p>✓ Authors:{" "}

                                <b>{rec.sharedAuthors?.map(a => `${a.firstName} ${a.lastName}`)
                                    .join(", ")}</b>
                            </p> {/*map shared authors list to separate authors*/}

                            <p>✓ Genres:{" "}

                                <b>{rec.sharedGenres?.map(g => g.name).join(", ")}</b>
                            </p> {/* ?. means only run .map() if this exists (and isn't undefined)*/}

                            <p>✓ Themes:{" "}

                                <b>{rec.sharedThemes?.map(t => t.name).join(", ")}</b></p>

                            <p>✓ Demographics:{" "}

                                <b>{rec.sharedDemographics?.map(d => d.name).join(", ")}</b></p>

                            <p>✓ Serialisation:{" "}

                                <b>{rec.sharedSerialisations?.map(s => s.name).join(", ")}</b></p>

                        </div>

                    </div>
                ))}
        </div>
    );
}

export default RecommendationList;