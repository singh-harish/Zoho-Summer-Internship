<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="java.util.* "%>
    
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Bill || Supermarket Application</title>
        <link rel="icon" type="image/x-icon" href="assets/img/favicon.ico" />
        <!-- Font Awesome icons (free version)-->
        <script src="https://use.fontawesome.com/releases/v6.1.0/js/all.js"></script>
        <!-- Google fonts-->
        <link href="https://fonts.googleapis.com/css?family=Saira+Extra+Condensed:500,700" rel="stylesheet" type="text/css" />
        <link href="https://fonts.googleapis.com/css?family=Muli:400,400i,800,800i" rel="stylesheet" type="text/css" />
        <!-- Core theme CSS (includes Bootstrap)-->
        <link href="css/styles.css" rel="stylesheet" />
    </head>
    <body id="page-top">
        <!-- Navigation-->
        <nav class="navbar navbar-expand-lg navbar-dark bg-primary fixed-top" id="sideNav">
            <a class="navbar-brand js-scroll-trigger" href="#page-top">
                <span class="d-none d-lg-block"><img class="img-fluid img-profile rounded-circle mx-auto mb-2" src="assets/img/profile.jpg" alt="..." /></span>
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarResponsive" aria-controls="navbarResponsive" aria-expanded="false" aria-label="Toggle navigation"><span class="navbar-toggler-icon"></span></button>
            <div class="collapse navbar-collapse" id="navbarResponsive">
                <ul class="navbar-nav">
                    <li class="nav-item"><a class="nav-link js-scroll-trigger" href="#about">About</a></li>
                    <li class="nav-item"><a class="nav-link js-scroll-trigger" href="#yourBill">Your Bill</a></li>
                </ul>
            </div>
        </nav>
        <!-- Page Content-->
        <div class="container-fluid p-0">
            <!-- About-->
            <section class="resume-section" id="about">
                <div class="resume-section-content">
                    <h1 class="mb-0">
                        SuperMarket
                        <span class="text-primary">Application</span>
                    </h1>
                    <div class="subheading mb-5">
                        1234 Chennai Road · Potheri, Chennai, India · (+91) 9455 40 8936 ·
                        <a href="mailto:supermarket@email.com">singh@gmail.com</a>
                    </div>
                    <p class="lead mb-5">Your Bill is Attached.</p>
                    <div class="social-icons">
                        <a class="social-icon" href="#!"><i class="fab fa-linkedin-in"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-github"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-twitter"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-facebook-f"></i></a>
                    </div>
                </div>
            </section>
            <hr class="m-0" />
            
            <!-- Bill Section -->
            <section class="resume-section" id="yourBill">
                <div class="resume-section-content container">
                    <h2 class="mb-3">Your Bill</h2>
                    <%
                    LinkedHashMap<String, ArrayList<String>> map= (LinkedHashMap<String, ArrayList<String>>) request.getAttribute("map");
					int grandGrossTotal= 0;
                    int grandNetTotal= 0;
                    %> 
                    <table class="table">
                    		<thead>
                    			<tr class="row">
                    				<td class="col">Product Name</td>
                    				<td class="col">Quantity</td>
                    				<td class="col">Gross Total</td>
                    				<td class="col">Net Total</td>
                    			</tr>
                    		</thead>
                    		<tbody>
                    <%
                    for(Map.Entry<String, ArrayList<String>> element: map.entrySet()){
                    	String product= element.getKey();
                    	ArrayList<String> details= element.getValue();
                    	
                    	grandGrossTotal += Integer.parseInt(details.get(1));
                    	grandNetTotal += Integer.parseInt(details.get(2));
                    	%>
                    			<tr class="row">
                    				<td class="col"><h5><%= product %></h5></td>
                    				<td class="col"><%= details.get(0) %></td>
                    				<td class="col"><%= details.get(1) %></td>
                    				<td class="col"><%= details.get(2) %></td>
                    			</tr>
                    	<%
                    }
                    %>			
                    			<tr class="row">
                    				<td class="col"><h4>Total Amount</h4></td>
                    				<td class="col"></td>
                    				<td class="col"><%= grandGrossTotal %></td>
                    				<td class="col"><%= grandNetTotal %></td>
                    			</tr>
                    			<tr class="row">
                    				<td class="col"><h4>You Saved</h4></td>
                    				<td class="col"></td>
                    				<td class="col"></td>
                    				<td class="col"><%= grandGrossTotal - grandNetTotal %></td>
                    			</tr>
                    		</tbody>
                    	</table>
                </div>
            </section>
            <hr class="m-0" />
        </div>
        
        <!-- Bootstrap core JS-->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
        <!-- Core theme JS-->
        <script src="js/scripts.js"></script>
    </body>
</html>
