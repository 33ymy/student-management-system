package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	static String url="jdbc:mysql://localhost:3306/test1?useSSL=false";
	static String username="root";
	static String password="root";
	static Connection conn = null;
	//链接数据库
	public static Connection getCon(){
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn = DriverManager.getConnection(url,username,password);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
	//关闭数据库
	public static void closeCon(){
		try{
			conn.close();
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
}
