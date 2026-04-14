package Dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.mysql.jdbc.Connection;

import javaBean.Students;

import test.DBUtil;

public class AddStudentDao {
	public int addStudent(String sid,String sname,String sage){
		int rs=0;
		Connection con = (Connection) DBUtil.getCon();
		String sql="insert into student values(?,?,?)";
		
		try{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, sid);
			ps.setString(2, sname);
			int sage1 = Integer.parseInt(sage);
			ps.setInt(3, sage1);
			rs = ps.executeUpdate();
		}catch (SQLException e){
			e.printStackTrace();
		}
		return rs;
	}

}
