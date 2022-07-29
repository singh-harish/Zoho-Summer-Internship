import React from 'react';
import { Button, Card, CardBody } from 'reactstrap';
import { ToastContainer, toast } from 'react-toastify';
import "../css/Migration.css"

function Header(){
    const btnHandle=()=>{
        toast("Hi!! This is Toast Message");
    }
    return (
        <div className='jumbotron text-center'>
            <Card className="my-2 bg-warning">
                <CardBody>
                <h1>Welcome to Courses Application</h1>
                <Button onClick={btnHandle}> Click Me</Button>
                </CardBody>
            </Card>
            <ToastContainer />
        </div>
    )
}

export default Header;