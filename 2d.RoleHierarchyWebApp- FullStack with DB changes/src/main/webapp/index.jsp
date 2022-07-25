<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","private");
response.setHeader("Cache-Control","no-store");
response.setHeader("Cache-Control","must-revalidate");
response.setHeader("Cache-Control","max-age=0");
response.setHeader("Pragma","no-cache");
response.setHeader("Expires","0");
response.setHeader("Vary","*"); 
response.setDateHeader ("Expires", 0);

if(session.getAttribute("userName")==null){
	response.sendRedirect("signLog.jsp");

%> 

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*, Master.dbCommands, Master.utility, java.sql.*, com.google.gson.Gson, com.google.gson.reflect.TypeToken"%>

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Role Hierarchy</title>
        <link rel="icon" type="image/x-icon" href="assets/favicon.ico" />
        <!-- Font Awesome icons (free version)-->
        <script src="https://use.fontawesome.com/releases/v6.1.0/js/all.js" ></script>
        <!-- Google fonts-->
        <link href="https://fonts.googleapis.com/css?family=Catamaran:100,200,300,400,500,600,700,800,900" rel="stylesheet" />
        <link href="https://fonts.googleapis.com/css?family=Lato:100,100i,300,300i,400,400i,700,700i,900,900i" rel="stylesheet" />
        <!-- Core theme CSS (includes Bootstrap)-->
        <link href="css/styles.css" rel="stylesheet" />
    </head>
    <body id="page-top">
        <!-- Navigation-->
        <nav class="navbar navbar-expand-lg navbar-dark navbar-custom fixed-top">
            <div class="container px-5">
                <a class="navbar-brand" href="#page-top">Role Hierarchy</a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarResponsive" aria-controls="navbarResponsive" aria-expanded="false" aria-label="Toggle navigation"><span class="navbar-toggler-icon"></span></button>
                <div class="collapse navbar-collapse" id="navbarResponsive">
                    <ul class="navbar-nav ms-auto">
                        <li class="nav-item"><a class="nav-link" href="logout">Log Out</a></li>
                        <li class="nav-item bg-danger"><a class="nav-link" href="logout"><%= session.getAttribute("userName") %> </a></li>
                    </ul>
                </div>
            </div>
        </nav>
        <!-- Header-->
        <header class="masthead text-center text-white">
            <div class="masthead-content">
                <div class="container px-5">
                    <h1 class="masthead-heading mb-0">Role Hierarchy</h1>
                    <h2 class="masthead-subheading mb-0">- Harish Singh</h2>
                    <a class="btn btn-primary btn-xl rounded-pill mt-5" href="404.jsp">Learn More</a>
                </div>
            </div>
            <div class="bg-circle-1 bg-circle"></div>
            <div class="bg-circle-2 bg-circle"></div>
            <div class="bg-circle-3 bg-circle"></div>
            <div class="bg-circle-4 bg-circle"></div>
        </header>
        <!-- Content section 1-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.1: Add Root Role</h2>
                            
                            <form action="addRootRole" method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Root Role" name="rootRole" required />
                            	</div>
                            	<button type="submit" name="button">Submit</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Content section 2-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/02.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6">
                        <div class="p-5">
                            <h2 class="display-5">Op.2: Add Sub Role</h2>
                            
                            <form action="addSubRole" method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Sub Role" name="subRole" required />
                            	</div>
                            	<div class="input-field">
                            		<input type="text" placeholder="Reporting To Role" name="reportingToRole" required />
                            	</div>
                            	<button type="submit" name="button">Submit</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 3-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.3: Display Roles</h2>
                            <form method="post">
                            	<button type="submit"  value="displayRole" name ="submit">Click</button>
                            </form>
                            <br>
                            <table class="table">
                            	<tr>
                            		<% 
                            			String ok= request.getParameter("submit");	
                            			if(ok!=null && ok.equals("displayRole")){
                            				ArrayList<String> roles= dbCommands.retLevelOrderTraversal();
    		                            	for(String role: roles){
    		                        %>      	<th><h5> <%= role %> </h5> </th>
    		                            <%  }  %>		
                            		 <% } %>
		                            	
                            	</tr>
                            </table>	
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Content section 4-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/02.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6">
                        <div class="p-5">
                            <h2 class="display-5">Op.4: Delete Role</h2>
                            
							<form action="delRole" method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Delete Role" name="delRole" required />
                            	</div>
                            	<div class="input-field">
                            		<input type="text" placeholder="Transfer To Role" name="transferToRole" required />
                            	</div>
                            	<button type="submit" name="button">Submit</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 5-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.5: Add User</h2>
                            
                            <form action="addUsername" method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Add UserName" name="userName" required />
                            	</div>
                            	<div class="input-field">
                            		<input type="text" placeholder="To Role" name="role" required />
                            	</div>
                            	<button type="submit" name="button">Submit</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Content section 6-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/02.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6">
                        <div class="p-5">
                            <h2 class="display-5">Op.6: Display Users</h2>
                            <form method="post">
                            	<button type="submit"  value="displayUsers" name ="submit">Click</button>
                            </form>
                            <br>
                            	<table class="table">
                            	<% 
                            		ok= request.getParameter("submit");	
                        			if(ok!=null && ok.equals("displayUsers")){
                        				LinkedHashMap<String, ArrayList<String>> map= dbCommands.getUsersAndRole();
		                            	
		                            	for(Map.Entry<String, ArrayList<String>> element: map.entrySet()){
		                            		String role= element.getKey();
		                            		ArrayList<String> names= element.getValue();
		                            		
		                            		for(String name: names){
		                            			%>
		                            	<tr>      	<td><h5> <%= name %> </h5> </td>
				                    				<td> : </td>
				                            		<td><h5> <%= role %> </h5> </td> 
				                        </tr>
		                            			<%   			
		                            		}
		                            	}
                        			}
                     			%>
                                </table>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 7-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.7: Display Users and SubUsers</h2>
                            <form method="post">
                            	<button type="submit"  value="displayUsersAndSubUsers" name ="submit">Click</button>
                            </form>
                            <br>
                            <table class="table">
                            		<% 
	                            		ok= request.getParameter("submit");	
	                        			if(ok!=null && ok.equals("displayUsersAndSubUsers")){
			                            	
	                        				LinkedHashMap<ArrayList<String>, ArrayList<String>> map= dbCommands.getUsersAndSubusers();
			                            	
			                            	for(Map.Entry<ArrayList<String>, ArrayList<String>> element: map.entrySet()){
			                            		ArrayList<String> users= element.getKey();
			                            		ArrayList<String> subUsers= element.getValue();
			                        %>
			                           <tr>
			                        <%	for(String user: users){  %>
	                            			<td><h5> <%= user %> </h5> </td>  
	                            	 <% } %>                  						                            			 
	                            			 	<td> : </td>
	                            	<%			
	                            				for(String subUser: subUsers) {
	                            	%>
		                            				<td><h5> <%= subUser %> </h5></td>
		                            		 <% } %>
		                               </tr>
		                            		 <% } } %>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Content section 8-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/02.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6">
                        <div class="p-5">
                            <h2 class="display-5">Op.8: Delete User</h2>
                            
                            <form action="delUsername" method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Delete Role" name="userNameToDelete" required />
                            	</div>
                            	<button type="submit" name="button">Submit</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 9-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.9: Number of Users from Top</h2>
                            
                            <form method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="Username" name="userPriority" required />
                            	</div>
                            	<button type="submit" value="userFromTop" name="submit">Submit</button>
                            </form>
                            <br>
                          	<% 
                           		ok= request.getParameter("submit");	
                          		String userPriority= request.getParameter("userPriority");
                          		
                       			if(ok!=null && ok.equals("userFromTop")){
                       				int result= dbCommands.numberOfUsersFromTop(userPriority);
	                            %>
			                    <h2> <%= result %> </h2>
	                        <%  } %>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Content section 10-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/02.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6">
                        <div class="p-5">
                            <h2 class="display-5">Op.10: Height of Role Hierarchy</h2>
                            <form method="post">
                            	<button type="submit"  value="heightOfHierarchy" name ="submit">Click</button>
                            </form>
                            <br>
                        	<% 
                        		ok= request.getParameter("submit");	
                       			if(ok!=null && ok.equals("heightOfHierarchy")){
                       				String rootRole= utility.getRootRole();
                       				int height= dbCommands.calcHeight(rootRole);
	                            %>
			                    	<h2> <%= height %> </h2>
 	                        <%  } %>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 11-->
        <section id="scroll">
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/01.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-5">Op.11: Common Boss of Users from Top</h2>
                            
                            <form method="post">
                            	<div class="input-field">
                            		<input type="text" placeholder="User 1" name="user1" required />
                            	</div>
                            	<div class="input-field">
                            		<input type="text" placeholder="User 2" name="user2" required />
                            	</div>
                            	<button type="submit" value="commonBoss" name="submit">Submit</button>
                            </form>
                            <br>
                          	<% 
                           		ok= request.getParameter("submit");	
                          		String user1= request.getParameter("user1");
                          		String user2= request.getParameter("user2");
                          		
                       			if(ok!=null && ok.equals("commonBoss")){
                       				String boss= dbCommands.commonBoss(user1, user2);
                       				ArrayList<String> names= utility.getUsersWithRole(boss);
	                            %>
	                            <h2> <%= boss %> </h2>
	                            <br>
	                            <% for(String name: names) { %>
			                    	<h5> <%= name %></h5>
	                        <% } } } %>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Content section 3-->
        <section>
            <div class="container px-5">
                <div class="row gx-5 align-items-center">
                    <div class="col-lg-6 order-lg-2">
                        <div class="p-5"><img class="img-fluid rounded-circle" src="assets/img/03.jpg" alt="..." /></div>
                    </div>
                    <div class="col-lg-6 order-lg-1">
                        <div class="p-5">
                            <h2 class="display-4">Let's Rock!</h2>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <!-- Footer-->
        <footer class="py-5 bg-black">
            <div class="container px-5"><p class="m-0 text-center text-white small">Copyright &copy; Harish Singh 2022</p></div>
        </footer>
        <!-- Bootstrap core JS-->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
        <!-- Core theme JS-->
        <script src="js/scripts.js"></script>
    </body>
</html>
