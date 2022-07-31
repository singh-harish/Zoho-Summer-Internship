package Servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Master.UtilFunctions;

/**
 * Servlet implementation class buyProducts
 */
@WebServlet("/buy-products")
public class buyProducts extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public buyProducts() {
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
		
		ArrayList<String> product = new ArrayList<>();
		ArrayList<String> quantity = new ArrayList<>();
		
		for(int i=1; i<=4; i++) {
			product.add(request.getParameter("product"+String.valueOf(i)));
			quantity.add(request.getParameter("qty"+String.valueOf(i)));
		}
		
		LinkedHashMap<String, ArrayList<String>> map= new LinkedHashMap<String, ArrayList<String>>();
		
		for(int i=0; i<4; i++) {
			ArrayList<String> arr= new ArrayList<>();
			arr.add(quantity.get(i));
			try {
				arr.addAll(UtilFunctions.generateBill(product.get(i), quantity.get(i)));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			map.put(product.get(i), arr);
		}
		
		request.setAttribute("map", map);
		request.getRequestDispatcher("bill.jsp").forward(request, response);
		
	}

}
