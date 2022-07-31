package Master;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UtilFunctions {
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
	
	public static String getParentFromCategory(String category) throws SQLException {
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql= "select parent from category where category= (?)";
		PreparedStatement ps;
		ResultSet rs= null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, category);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return rs.getString("parent");	
	}
	
	public static Integer getDiscountFromCategory(String category) throws SQLException {
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		
		String sql= "select discount from category where category= (?)";
		PreparedStatement ps;
		ResultSet rs= null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, category);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return rs.getInt("discount");	
	}
	
	public static ArrayList<String> generateBill(String product, String qty) throws SQLException {
		
		loadDriver(dbDriver);
		Connection conn = getConnection();
		ArrayList<String> result= new ArrayList<>();
		
		String sql= "select * from products join category on products.id=category.id where product= (?)";
		PreparedStatement ps;
		ResultSet rs= null;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, product);
			rs= ps.executeQuery();
			rs.next();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		int price= rs.getInt("price");
		
		
		if(rs.getString("discountonqty") == null) {
			
			int finalDiscount= Math.max(rs.getInt("discountinper"), rs.getInt("discount"));
			String parent= rs.getString("parent");
			
			while(parent != null) {
				int discount= UtilFunctions.getDiscountFromCategory(parent);
				finalDiscount= Math.max(finalDiscount, discount);
				parent= UtilFunctions.getParentFromCategory(parent);
			}
			
			int grossTotal= price*Integer.parseInt(qty);
			int netTotal=  (int) ((double)grossTotal - (double)((double)finalDiscount/(double)100)*grossTotal);
			result.add(String.valueOf(grossTotal));
			result.add(String.valueOf(netTotal));
			
		}
		else {
			
			String[] discQty=  rs.getString("discountonqty").split("\\+");
			int buyQty= Integer.parseInt(discQty[0]);
			int getFreeQty= Integer.parseInt(discQty[1]);
			int payForQty= 0;
			int quantity= Integer.parseInt(qty);
			int offerQty= buyQty + getFreeQty;
			
			while(quantity >= offerQty) {
				payForQty += buyQty;
				quantity -= offerQty;
			}
			payForQty += quantity;
			
			int grossTotal= price*Integer.parseInt(qty);
			int netTotal= price*payForQty;
			result.add(String.valueOf(grossTotal));
			result.add(String.valueOf(netTotal));
			
		}
		
		return result;
	}
}
