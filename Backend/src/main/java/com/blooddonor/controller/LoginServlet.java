package com.blooddonor.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.blooddonor.dao.DonorDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        PrintWriter out = response.getWriter();

        try {

            DonorDAO dao = new DonorDAO();

            boolean result = dao.loginDonor(email, password);

            if (result) {

                HttpSession session = request.getSession(true);

                session.setAttribute("donorEmail", email);

                System.out.println("========== LOGIN DETAILS ==========");
                System.out.println("LOGIN SESSION ID: " + session.getId());
                System.out.println("LOGIN EMAIL: " + session.getAttribute("donorEmail"));
                System.out.println("===================================");

                response.sendRedirect( request.getContextPath() + "/DonorDashboardServlet");

            } else {

                out.println("<h2>Invalid Email or Password!</h2>");
                out.println("<a href='http://127.0.0.1:5500/login.html'>Try Again</a>");

            }

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Login Error! Please try again.</h2>");
        }
    }
}
