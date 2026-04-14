package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class test2 {

	
	/*≤È—Ø
	 * */
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/test1?useSSL=false";
		String username="root";
		String password="root";
		try{
			Class.forName("com.mysql.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, username, password);
			Statement st = conn.createStatement();
			String sql="select * from student";
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				System.out.println(rs.getString("sid"));
				System.out.println(rs.getString("sname"));
				System.out.println(rs.getString("sage"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
