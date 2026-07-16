import {Link} from "react-router-dom";

function MangaCard({manga}) { // pass in the "prop" i.e. parameter
    return (

        <Link
            to={`/manga/${manga.mangaId}`}
            className="card"
        >

                <div className="card-text">
                    <h3>{manga.title}</h3>

                    <p>{manga.titleEnglish}</p>
                    <p>{manga.titleJapanese}</p>
                    <p>Released {manga.startDate}</p>

                </div>

                <img
                    src={manga.mainPicture}
                    alt={"Cover of " + manga.title}
                />
        </Link>
    );
}

export default MangaCard; // pass the function itself, not MangaCard() - execute the function and pass on its return value