/*
Provides selection logic and UI rendering for general checkbox groups; this is used in
the genre and demographics checkbox selection in SearchFilters.
 */
function CheckboxGroup({
                           title,
                           items,
                           idKey,
                           selectedItems,
                           setSelectedItems,
    setCurrentPage
                       }) {

    /*
    This function controls the state of selected options (e.g. genres). If a genre was selected, it will automatically run
    handleGenreChange() and add the genre to the selectedGenres. However, if is unchecked before being searched,
    this function must then remove that genre from the selected genres again.
     */
    function toggleSelection(id) {

        // reset pagination whenever filter changes
        setCurrentPage(1);

        if (selectedItems.includes(id)) {

            setSelectedItems(
                selectedItems.filter(
                    item => item !== id
                )
            );

        } else {

            setSelectedItems([
                ...selectedItems,
                id
            ]);

        }
    }

    // Checkbox rendering
    return (
        <div className="checkbox-group">

            <h3>{title}</h3>

            {items.map(item => (

                <label key={item[idKey]}>

                    <input
                        type="checkbox"
                        checked={
                            selectedItems.includes(item[idKey])
                        }
                        onChange={() =>
                            toggleSelection(item[idKey])
                        }
                    />

                    {item.name}

                </label>

            ))}

        </div>
    );
}


export default CheckboxGroup;