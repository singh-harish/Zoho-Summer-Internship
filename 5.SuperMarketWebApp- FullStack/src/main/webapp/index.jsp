<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Home || Supermarket Application</title>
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
                    <li class="nav-item"><a class="nav-link js-scroll-trigger" href="#buyProducts">Buy Products</a></li>
                    <li class="nav-item"><a class="nav-link js-scroll-trigger" href="#addCategory">Add Category</a></li>
                    <li class="nav-item"><a class="nav-link js-scroll-trigger" href="#addProduct">Add Product</a></li>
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
                        <a href="mailto:supermarket@email.com">supermarket@email.com</a>
                    </div>
                    <p class="lead mb-5">SuperMarket Application build for smooth Billing Experience.</p>
                    <div class="social-icons">
                        <a class="social-icon" href="#!"><i class="fab fa-linkedin-in"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-github"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-twitter"></i></a>
                        <a class="social-icon" href="#!"><i class="fab fa-facebook-f"></i></a>
                    </div>
                </div>
            </section>
            <hr class="m-0" />
            
            <!-- Experience-->
            <section class="resume-section" id="buyProducts">
                <div class="resume-section-content">
                    <h2 class="mb-2">Add Products To Buy</h2>
                    <form action="buy-products" method="post">
		                <div class="container onelineparent">
		                    <div class="onelinechild">Product Name</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="product1" required>
		                    </div>
		                    <div class="onelinechild">Product Quantity</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="qty1" required>
		                    </div>
		                </div>
		                
		                <div class="container onelineparent">
		                    <div class="onelinechild">Product Name</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="product2" required>
		                    </div>
		                    <div class="onelinechild">Product Quantity</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="qty2" required>
		                    </div>
		                </div>
		                
		                <div class="container onelineparent">
		                    <div class="onelinechild">Product Name</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="product3" required>
		                    </div>
		                    <div class="onelinechild">Product Quantity</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="qty3" required>
		                    </div>
		                </div>
		                
		                <div class="container onelineparent">
		                    <div class="onelinechild">Product Name</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="product4" required>
		                    </div>
		                    <div class="onelinechild">Product Quantity</div>
		                    <div class="input-field onelinechild">
		                        <input type="text" name="qty4" required>
		                    </div>
		                </div>
		                <button class="button" type="submit">Generate Bill</button>
                	</form>
                </div>
            </section>
            <hr class="m-0" />
            
            <!-- Add Category -->
            <section class="resume-section" id="addCategory">
                <div class="resume-section-content">
                    <h2 class="mb-2">Add Category</h2>
                    <form action="add-category" method="post">
	                <div class="container">
	                    <div>Category Name</div>
	                    <div class="input-field">
	                        <input type="text" name="category_name" required>
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Parent Category</div>
	                    <div class="input-field">
	                        <input type="text" name="parent_category">
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Percentage Discount</div>
	                    <div class="input-field">
	                        <input type="text" name="discount_perc" required>
	                    </div>
	                </div>
	                <button class="button" type="submit">Add Category</button>
                </form>
                </div>
            </section>
            <hr class="m-0" />
            
            <!-- Add Product -->
            <section class="resume-section" id="addProduct">
                <div class="resume-section-content">
                <h2 class="mb-2">Add Product</h2>
               	<form action="add-product" method="post">
	                <div class="container">
	                    <div>Product Name</div>
	                    <div class="input-field">
	                        <input type="text" name="product_name" required>
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Product Price</div>
	                    <div class="input-field">
	                        <input type="text" name="product_price" required>
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Product Category</div>
	                    <div class="input-field">
	                        <input type="text" name="product_category" required>
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Percentage Discount (IF ANY)</div>
	                    <div class="input-field">
	                        <input type="text" name="discount_perc" >
	                    </div>
	                </div>
	                <div class="container">
	                    <div>Quantity Discount (Format "X+Y": Buy X, get Y free) (IF ANY)</div>
	                    <div class="input-field">
	                        <input type="text" name="discount_qty" >
	                    </div>
	                </div>
	                <button class="button" type="submit">Add Product</button>
                </form>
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
