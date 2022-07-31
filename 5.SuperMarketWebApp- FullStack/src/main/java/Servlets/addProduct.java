package Servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class addProduct
 */
@WebServlet("/add-product")
public class addProduct extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private static String dbUrl = "jdbc:mysql://localhost:3306/supermarket";
	private static String uname = "root";
	private static String pass = "";
	private static String dbDriver = "com.mysql.cj.jdbc.Driver";
	
	public static void loadDriver(String dbDriver) {
		try {
			Class.forName(dbDriver);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(dbUrl,uname,pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addProduct() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String productName= request.getParameter("product_name");
		String productPrice= request.getParameter("product_price");
		String productCategory= request.getParameter("product_category");
		String discountPerc= request.getParameter("discount_perc");
		String discountQty= request.getParameter("discount_qty");
		
		loadDriver(dbDriver);
		Connection conn = getConnection();

		String sql = "insert into products (id, product, price, discountonqty, discountinper) values ((select id from category where category= (?)),?,?,?,?)";
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, productCategory);
			ps.setString(2, productName);
			ps.setInt(3, Integer.parseInt(productPrice));
			ps.setString(4, (discountQty=="") ? null : discountQty);
			ps.setInt(5, (discountPerc=="") ? 0 : Integer.parseInt(discountPerc));
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		response.sendRedirect("index.jsp");
	}

}
