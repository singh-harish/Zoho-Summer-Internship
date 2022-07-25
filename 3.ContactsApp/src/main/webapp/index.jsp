<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ page import= "Master.contactDB, java.sql.*"%>
       
<!DOCTYPE html>
<html>
	<head>
		<meta charset="utf-8">
		<title>Contact Form</title>
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css">
		<!-- MATERIAL DESIGN ICONIC FONT -->
		<link rel="stylesheet" href="fonts/material-design-iconic-font/css/material-design-iconic-font.min.css">
		<!-- STYLE CSS -->
		<link rel="stylesheet" href="css/style.css">
	</head>

	<body>
		<div class="wrapper">
			<div class="inner">
				<form method="post" action="addContact">
					<h3>Add Contact</h3>
					<label class="form-group">
						<input type="text" class="form-control" name="name" required>
						<span>Your Name</span>
						<span class="border"></span>
					</label>
					<label class="form-group">
						<input type="text" class="form-control" name="mail" required>
						<span >Your Mail</span>
						<span class="border"></span>
					</label>
					<label class="form-group" >
						<textarea id="" class="form-control" name="mobile" required></textarea>
						<span >Your Mobile</span>
						<span class="border"></span>
					</label>
					<button>Submit 
						<i class="zmdi zmdi-arrow-right"></i>
					</button>
				</form>
			</div>
		</div>
		
		<div class="wrapper">
			<div class="inner">
				<% 
					ResultSet rs= contactDB.getResultSet(); 
				%>
				<table class="table">
					<tr>
						<td>NAME</td>
						<td>MAIL</td>
						<td>MOBILE</td>
					</tr>
				<%
					while(rs.next()){
						String name= rs.getString("name");
						String mail= rs.getString("mail");
						String mobile= rs.getString("mobile");
				%>
						<tr> 
							<td> <%= name %> </td>
							<td> <%= mail %> </td>
							<td> <%= mobile %> </td>
						</tr>		
						
				<% } %>	
				</table>
				
			</div>
		</div>
	</body>
</html>