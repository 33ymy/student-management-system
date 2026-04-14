package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.DeleteStudentDao;
import Dao.UpdateStudentDao;

public class DeleteStudentServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		//获取前台页面的数据
		String sid = req.getParameter("sid");
		//调用dao的插入学生的方法
		DeleteStudentDao asd = new DeleteStudentDao();
		int rs = asd.deleteStudent(sid);
		if(rs!=0){
			System.out.println("删除成功");
			req.getRequestDispatcher("slist").forward(req, resp);
		}else{
			System.out.println("删除失败");
		}
	}
	

}
