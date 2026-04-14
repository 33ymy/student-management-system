package Dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mysql.jdbc.Connection;

import javaBean.Students;
import test.DBUtil;

public class StudentDao {//类名StudentDao
	
	public List<Students> selectStudent(){
		List<Students> uList = null;//变量的定义
		Connection con = (Connection) DBUtil.getCon();
		try{
			Statement st = con.createStatement();
			String sql = "select * from students" ;
//			System.out.println("DAO被调用了");
			ResultSet rs = st.executeQuery(sql);
//			System.out.println("DAO被调用了");			
			uList = new ArrayList<Students>();
//			System.out.println("DAO被调用了");
			while(rs.next()){
				Students u = new Students();
				u.setSid(rs.getString("sid"));
				u.setSname(rs.getString("sname"));
				u.setSage(rs.getInt("Sage"));
				uList.add(u);//变量的赋值
			}
		}catch (SQLException e){
			e.printStackTrace();
		}
		return uList;
	}

}

