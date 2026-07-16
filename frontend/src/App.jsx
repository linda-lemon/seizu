import { BrowserRouter, Routes, Route } from "react-router-dom"; //router??

import SearchPage from "./pages/SearchPage";
import MangaDetailsPage from "./pages/MangaDetailsPage";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<SearchPage />} />
                <Route path="/manga/:id" element={<MangaDetailsPage />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;