package Dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Connection;

import javaBean.User;
import test.DBUtil;

public class LoginDao {
	
	public User checkLogin(String username,String password){
		User u = null;
		Connection con = (Connection) DBUtil.getCon();
		try{
			Statement st = con.createStatement();
			String sql = "select * from user where username='"+username+"' and password='"+password+"'";
 
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				u = new User();
				u.setUsername(rs.getString("username"));
				u.setPassword(rs.getString("password"));
			}
		}catch (SQLException e){
			e.printStackTrace();
		}
		return u;
	}

}
