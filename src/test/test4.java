package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
 

import javaBean.Students;


public class test4 {

	
	public static void main (String[] args){
		//模拟前台页面数据
		Students s = new Students();
		s.setSname("bbb");
		s.setSid("2025002");
		s.setSage(25);
		
		Connection con = DBUtil.getCon();
		String sql = "insert into student values(?,?,?)";
		try{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, s.getSid());
			ps.setString(2, s.getSname());
			ps.setInt(3,s.getSage());
			int rs = ps.executeUpdate();
			if(rs!=0){
				System.out.println("插入成功");
			}else{
				System.out.println("插入失败");
			}
		}catch(Exception e){
			e.printStackTrace();
			
		}
	}
}
