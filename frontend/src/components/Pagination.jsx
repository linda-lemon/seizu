function Pagination({ currentPage, setCurrentPage }) {

    function nextPage() {
        setCurrentPage(currentPage + 1);
    }

    function prevPage() {
        if (currentPage > 1) {
            setCurrentPage(currentPage - 1);
        }
    }

    return (
        <div className="pagination">

            <button
                onClick={prevPage} /*pass in function*/
                disabled={currentPage === 1}
            >
                Prev
            </button>

            <span>Page {currentPage}</span>

            <button onClick={nextPage}>
                Next
            </button>

        </div>
    );
}

export default Pagination;