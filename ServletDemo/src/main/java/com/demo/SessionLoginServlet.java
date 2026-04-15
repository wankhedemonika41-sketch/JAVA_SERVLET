package com.demo;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SessionLoginServlet extends HttpServlet{
    protected void doPost(HttpServletRequest request , HttpServletResponse response)throws ServletException , IOException{
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        //create session
        HttpSession session = request.getSession();
        session.setAttribute("user",username);

        out.println("<h2>Login Successfull</h2>");
        out.println("<a href='welcome'>Go to welcome page</a>");
    }
    
}
