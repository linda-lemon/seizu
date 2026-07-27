import {useNavigate} from "react-router-dom";

function TopBar({title}) {

    const navigate = useNavigate();

    return (
        <div className="topbar">

            <h1>{title}</h1>

            <button
                className="home-button"
                onClick={() => navigate("/")}
            >
                Home
            </button>

        </div>
    );
}

export default TopBar;