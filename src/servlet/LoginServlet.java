package servlet;

import java.io.IOException;
import javaBean.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.LoginDao;

public class LoginServlet extends HttpServlet{

	protected void doGet(HttpServletRequest req,HttpServletResponse resp)
		throws ServletException, IOException {
		//获取前台页面的数据（用户名，密码）
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		LoginDao ld = new LoginDao();
		User user = ld.checkLogin(username,password);

		if(user!=null){
//			req.setAttribute("username", username);

			req.getRequestDispatcher("slist").forward(req, resp);

		}else{
			req.getRequestDispatcher("Error.jsp").forward(req, resp);

		}
	}
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException {
		doGet(req,resp);
	}

}
