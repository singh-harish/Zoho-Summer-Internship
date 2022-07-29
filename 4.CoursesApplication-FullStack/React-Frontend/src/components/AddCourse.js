import React, { Fragment, useEffect, useState } from "react";
import { Button, Container, Form, FormGroup, Input} from "reactstrap";
import base_url from "./../api/bootapi";
import axios from "axios";
import { toast } from "react-toastify";

function AddCourse() {

    const [course, setCourse]= useState({});

    useEffect(() => {
        document.title= "Add Course || Capla Softwasa";
    }, []);

    function handleForm(e) {
        postDataToServer(course);
        e.preventDefault(); 
    }

    function postDataToServer(data) {
        axios.post(`${base_url}/courses`, data).then(
            (response)=>{
                toast.success("Course Added Successfully");
                setCourse({id:"", title:"", desc:""});
            },
            (error)=>{
                toast.error("Something Went Wrong");
            }
        ) 
    }

    return (
        <Fragment>
            <h1 className="text-center my-3">Fill Course Details</h1>
            <Form onSubmit={handleForm}>
                <FormGroup>
                    <label for="userId">Course ID </label>    
                    <Input id="userId" name="userId" placeholder="Enter ID" type="text" 
                    onChange={(e)=>{
                        setCourse({...course, id: e.target.value})
                    }}/>
                </FormGroup>
                <FormGroup>
                    <label for="title">Title </label>
                    <Input id="title" name="title" placeholder="Enter Title" type="text"
                    onChange={(e)=>{
                        setCourse({...course, title: e.target.value})
                    }}/>
                </FormGroup>
                <FormGroup>
                    <label for="desc">Description </label>
                    <Input id="desc" name="desc" placeholder="Enter Description" type="textarea" style={{height: 150}}
                    onChange={(e)=>{
                        setCourse({...course, desc:  e.target.value})
                    }}/>
                </FormGroup>
                <Container className="text-center">
                    <Button  type="submit" color="success">Add</Button>
                    <Button type="reset" color="warning ml-3">Clear</Button>
                </Container>
            </Form>
        </Fragment>
    )
}

export default AddCourse;