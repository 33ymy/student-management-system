package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.AddStudentDao;

public class AddStudentServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		//解决中文乱码问题
		req.setCharacterEncoding("utf-8");
		resp.setContentType("text/html;charset=utf-8");
		//获取前台页面的数据
		String sid = req.getParameter("sid");
		String sname = req.getParameter("sname");
		String sage = req.getParameter("sage");
		//调用dao的插入学生的方法
		AddStudentDao asd = new AddStudentDao();
		int rs = asd.addStudent(sid, sname, sage);
		if(rs!=0){
			System.out.println("插入成功");
			req.getRequestDispatcher("slist").forward(req, resp);
		}else{
			System.out.println("插入失败");
		}

	}

}
