import React,{ useEffect} from 'react';
import { Container } from 'reactstrap';

function AboutUs() {

    useEffect(()=>{
        document.title="AboutUs || Capla Softwasa";  
    },[]);
    
    return (
        <div class="jumbotron text-center" >
            <h1>About Application </h1>
            <p>React + Spring Boot Application demonstrating CRUD operations </p>
            <Container>
                <h2>Contact Details</h2>
                <p>Phone No : 1234567891 </p>
                <p>Email Address : abc@gmail.com</p>
                <p>Email Address : efg@gmail.com </p>
            </Container>
        </div>
    );
};
    
export default AboutUs;