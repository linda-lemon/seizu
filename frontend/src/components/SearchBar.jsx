function SearchBar({ query, setQuery }) {

    return (
        <div>
            <input
                value={query}
                onChange={(e) => setQuery(e.target.value)} //when user inputs text
                placeholder="Search by title..."
            />

        </div>
    );
}

export default SearchBar;