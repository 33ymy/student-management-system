package Dao;

import java.sql.PreparedStatement;

import test.DBUtil;

import com.mysql.jdbc.Connection;

public class DeleteStudentDao {
	public int deleteStudent(String sid ){
		int rs=0;
		Connection con = (Connection) DBUtil.getCon();
		String sql = "delete from student where sid = ? ";
		try {
			//‘§¥¶¿Ìsql”Ôæ‰
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, sid);
			rs = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}
}
