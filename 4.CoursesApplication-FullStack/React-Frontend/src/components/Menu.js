import React from "react";
import {
    ListGroup
} from 'reactstrap';
import { Link } from "react-router-dom";

function Menu() {
    return (
        <ListGroup>
            <Link to="/" className="list-group-item list-group-item-action" tag="a" action>
                Home
            </Link>
            <Link to="/add-course" className="list-group-item list-group-item-action" tag="a" action>
                Add Course
            </Link>
            <Link to="/view-courses" className="list-group-item list-group-item-action" tag="a" action>
                View All Course
            </Link>
            <Link to="/about-us" className="list-group-item list-group-item-action" tag="a" action>
                About Us
            </Link>
        </ListGroup>
    )
}
export default Menu;
