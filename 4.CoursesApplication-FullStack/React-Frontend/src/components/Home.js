import React, { useEffect } from "react";
import "../css/Migration.css"

function Home(){

    useEffect(() => {
        document.title= "Home || Capla Softwasa";
    }, []);

    return (
        <div>
            <div className="jumbotron text-center">
                <h1>Hello World from Harish Singh</h1>
            </div>
        </div>
    )
}
export default Home;