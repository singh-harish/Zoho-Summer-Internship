import axios from "axios";
import React from "react";
import { Button, Card, CardBody, CardTitle, CardSubtitle, Container} from "reactstrap";
import base_url from "../api/bootapi";
import { toast } from "react-toastify";
import { Link } from "react-router-dom";

function Course({ course, update }) {

    function deleteCourse(id) {
        axios.delete(`${base_url}/courses/${id}`).then(
            (response)=>{
                toast.success("Course Deleted");
                update(id);
            },
            (error)=>{
                toast.error("Course NOT Deleted");
            }
        )
    }

    return (
        <Card className="text-center" >
            {/* <img alt="fetching" src="https://picsum.photos/300/200"/> */}
            <CardBody>
                <CardTitle className="font-weight-bold" tag="h5">
                    { course.title }
                </CardTitle>
                <CardSubtitle className="mb-2 text-muted" tag="h6">
                    { course.desc }
                </CardSubtitle>
                <Container className="text-center">
                    <Link tag="a" to={`/update-course/${course.id}`} action>
                        <Button color="warning" id={course.id}>Update</Button>
                    </Link>
                    <Button color="danger"
                        onClick={()=>{
                            deleteCourse(course.id);
                        }}>Delete
                    </Button>
                </Container>
            </CardBody>
        </Card>
    )
}

export default Course;