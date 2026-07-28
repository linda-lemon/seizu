import MangaCard from "./MangaCard.jsx";

function SemanticRecommendationList({recommendations}) {

    console.log("Semantic Recommendation List received:", recommendations);

    return (
        <div className="results">
            {recommendations.map(rec => ( // map recommendations list to a single recommendation (rec)
                <div key={rec.manga.mangaId}>

                    <MangaCard
                        manga={rec.manga}
                    /> {/*reusing my MangaCard React component!*/}

                    <p>Synopsis similarity: <b>{Math.round(rec.score * 100)}%</b> {/*round score to nearest integer*/} </p>


                </div>
            ))}
        </div>
    );
}

export default SemanticRecommendationList;