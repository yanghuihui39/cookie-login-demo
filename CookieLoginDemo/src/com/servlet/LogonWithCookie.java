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
 * Servlet implementation class LogonWithCookie
 */
@WebServlet("/autologin")
public class LogonWithCookie extends HttpServlet {	
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
        //获取所有的Cookie，并存放在数组中
		Cookie[] cookies=request.getCookies();
		boolean found=false;
		if(cookies!=null){
        //遍历Cookie数组
			for(int i=0;i<cookies.length;i++){ 				
               Cookie c=cookies[i];
               //如果Cookie的名称为user，则获取cookie的值
               if(c.getName().equals("user")){  
	           HttpSession session=request.getSession();
               session.setAttribute("user", c.getValue());
	           PrintWriter out=response.getWriter();
	           out.println("欢迎:"+c.getValue());
	           found=true;
           }
			}
		}
		if(found==false){
			response.sendRedirect("./autologin.html");
		}		
	}
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
}
}
