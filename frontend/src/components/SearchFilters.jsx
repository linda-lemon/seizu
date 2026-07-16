import CheckboxGroup from "./CheckboxGroup.jsx";
import SearchBar from "./SearchBar.jsx";

function SearchFilters({
                           genres,
                           selectedGenres,
                           setSelectedGenres,
                           demographics,
                           selectedDemographics,
                           setSelectedDemographics,
                           matchMode,
                           setMatchMode,
                           setCurrentPage
                       }) {

    return (
        <div>

            <CheckboxGroup
                title="Genres"
                items={genres}
                idKey="genreId"
                selectedItems={selectedGenres}
                setSelectedItems={setSelectedGenres}
                setCurrentPage={setCurrentPage}
            />


            <CheckboxGroup
                title="Demographics"
                items={demographics}
                idKey="demographicId"
                selectedItems={selectedDemographics}
                setSelectedItems={setSelectedDemographics}
                setCurrentPage={setCurrentPage}
            />

            <h3>Match Mode</h3>

            <select
                value={matchMode}
                onChange={(e) => setMatchMode(e.target.value)}
            >
                <option value="any">Match Any</option>
                <option value="all">Match All</option>
            </select>

        </div>
    );
}

export default SearchFilters;