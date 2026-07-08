package com.kce.Server;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String user = request.getParameter("userName");
        String pass = request.getParameter("password");

        if (user.equalsIgnoreCase("administrator@kce.ac.in") && pass.equals("admin123")) {

            RequestDispatcher rd = request.getRequestDispatcher("Admin.jsp");
            
            rd.forward(request, response);
            

        } else {
			String username = user.split("@")[0];
            Cookie c = new Cookie("username", username); 
            response.addCookie(c);
            HttpSession session = request.getSession();
            session.setAttribute("email", username);
            RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
            rd.forward(request, response);
            }
        }
    }
