import React, { Fragment, useEffect, useState } from "react";
import { Button, Container, Form, FormGroup, Input} from "reactstrap";
import base_url from "./../api/bootapi";
import axios from "axios";
import { useParams } from "react-router-dom";
import { toast } from "react-toastify";

function UpdateCourse() {

    const [course, setCourse]= useState({});
    const {id} = useParams();

    useEffect(() => {
        document.title= "Update Course || Capla Softwasa";  

        axios.get(`${base_url}/courses/${id}`).then(
            (response) => {
                setCourse(response.data);
            },
            (error) => {
                toast.error("Course Loading Failed");
            }
        );
    }, []);

    function handleForm(e) {
        putDataToServer(course);
        e.preventDefault(); 
    }

    function putDataToServer(data) {
        axios.put(`${base_url}/courses`, data).then(
            (response)=>{
                toast.success("Course Updated Successfully");
                setCourse({id:"", title:"", desc:""});
            },
            (error)=>{
                toast.error("Something Went Wrong");
            }
        ) 
    }

    return (
        <Fragment>
            <h1 className="text-center my-3">Update Course Details</h1>
            <Form onSubmit={handleForm}>
                <FormGroup>
                    <label for="userId">Course ID </label>    
                    <Input id="userId" name="userId" value={course.id} type="text" 
                    onChange={(e)=>{
                        setCourse({...course, id: e.target.value})
                    }}/>
                </FormGroup>
                <FormGroup>
                    <label for="title">Title </label>
                    <Input id="title" name="title" value={course.title} type="text"
                    onChange={(e)=>{
                        setCourse({...course, title: e.target.value})
                    }}/>
                </FormGroup>
                <FormGroup>
                    <label for="desc">Description </label>
                    <Input id="desc" name="desc" value={course.desc} type="textarea" style={{height: 150}}
                    onChange={(e)=>{
                        setCourse({...course, desc:  e.target.value})
                    }}/>
                </FormGroup>
                <Container className="text-center">
                    <Button  type="submit" color="success" onClick={UpdateCourse}>Update</Button>
                    <Button type="reset" color="warning ml-3">Clear</Button>
                </Container>
            </Form>
        </Fragment>
    )
}

export default UpdateCourse;