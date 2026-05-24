package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Welcome
 */
@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<html><head></head><body>");
		HttpSession session = request.getSession();
        //通过session获取用户名属性
		Object user = session.getAttribute("user");
        //用户名不为空，跳转欢迎页面
		if(user!=null) { 
			out.println("欢迎"+user.toString());
		}else {
			response.sendRedirect("autologin.html");
		}
		out.println("</body></html>");
		out.flush();
	}
   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
   }
}
