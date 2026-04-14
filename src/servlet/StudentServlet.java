package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.StudentDao;

public class StudentServlet extends HttpServlet{
	protected void service(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException {
		StudentDao sd = new StudentDao();
		List studentList = sd.selectStudent();//从数据库拿到学生数据
		req.setAttribute("sList", studentList);//把数据传给前台页面studentList.jsp
		if(studentList!=null){
			req.getRequestDispatcher("StudentList.jsp").forward(req,resp);
		}else{
			System.out.println("没查到学生数据");
		}
	}
}
