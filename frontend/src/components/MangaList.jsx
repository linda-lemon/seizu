import MangaCard from "../components/MangaCard";

function MangaList({mangas}) {
    console.log("MangaList received:", mangas);

    return (
        <div className="results">
            {/*--- manga grid ---*/}
            {mangas.map(manga => (
                <MangaCard
                    key={manga.mangaId} /*will eventually be the manga ID; helps React identify elements in array*/
                    manga={manga} /*What does this mean?*/
                />
            ))}
        </div>
    )
}
export default MangaList;