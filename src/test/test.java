package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class test {
//		/**
//		 * JDBC链接数据库操作
//		 * 1、加载驱动
//		 * 2、创建链接（url,username,password）
//		 * 3、创建statement对象
//		 * 4、执行sql语句（增、删、改、查）
//		 * 5、处理结果集 
//		 * 6、关闭链接
//		 * @throws Exception
//		 * /
	
	
	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/test1?useSSL=false";
		String username="root";
		String password="root";
		Connection conn = DriverManager.getConnection(url,username,password);
		Statement st = conn.createStatement();
		String sql="delete from student where sid='2025001'";
//		String sql="update student sid='2025003' where sid='2025001'";
		 
		int rs =st.executeUpdate(sql);
		if(rs!=0){
			System.out.println("插入成功");
		}else{
			System.out.println("插入失败");
		}
		conn.close();
	}
}
