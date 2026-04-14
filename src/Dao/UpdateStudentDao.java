package Dao;



import java.sql.PreparedStatement;

import test.DBUtil;

import com.mysql.jdbc.Connection;

public class UpdateStudentDao {

	public int updateStudent(String sid,String sname,String sage){
		int rs=0;
		Connection con = (Connection) DBUtil.getCon();
		String sql = "update student set sname = ? ,sage = ? where sid = ?";
		 
		try {
			//‘§¥¶¿Ìsql”Ôæ‰
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, sname);
			int sage1 = Integer.parseInt(sage);
			ps.setInt(2, sage1);
			ps.setString(3, sid);
			 
			rs = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}
}
