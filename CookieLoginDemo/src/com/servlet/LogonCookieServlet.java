package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LogonCookieServlet
 */
@WebServlet("/login")
public class LogonCookieServlet extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//指定服务器输出内容的编码方式UTF-8,防止发生乱码
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<html><head></head><body>");
		//获取用户输入
		String user = request.getParameter("user");
		String password = request.getParameter("pwd");
		//进行用户名和密码是否正确的判断
		if ("zhangsan".equals(user) && "123".equals(password)) {
			HttpSession session = request.getSession();
            //通过session进行用户名属性保存
			session.setAttribute("user", user);
            //获取自动登录复选框内容
			String rem = request.getParameter("rem");
			if (rem != null) {
            //创建Cookie
				Cookie c = new Cookie("user", user);
				c.setMaxAge(60 * 60 * 24 * 7);
				response.addCookie(c);
			}
			out.println("登录成功！");
			out.print("<a href='" + response.encodeURL("./welcome") + "'>会员页</a>");
		} else {
			out.println("用户名或密码不正确");
		}
		out.println("</body></html>");
		out.flush();	
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
}
}
