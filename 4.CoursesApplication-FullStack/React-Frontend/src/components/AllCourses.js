import React, { useState, useEffect } from "react";
import Course from "./Course"
import base_url from "./../api/bootapi";
import axios from "axios"; 
import { toast } from "react-toastify";

function AllCourses() {

    const [courses, setCourses]= useState([]);

    useEffect(() => {
        document.title= "All Courses || Capla Softwasa";
        getAllCoursesFromServer();
    }, []);

    function getAllCoursesFromServer(){
        axios.get(`${base_url}/courses`).then(
            (response) => {
                toast.success("Courses Loaded");
                setCourses(response.data);
            },
            (error) => {
                toast.error("Courses Loading Failed");
            }
        );
    };

    function updateCoursesById(id) {
        setCourses(courses.filter((c) => c.id !== id))
    };

    return (
        <div className="text-center" >
            <h1>All Courses</h1>
            {
                courses.length>0 ?
                courses.map((item)=> <Course key={item.id} course= {item} update={updateCoursesById}/>) :
                "No Courses"
            }
        </div>
    )
}

export default AllCourses;