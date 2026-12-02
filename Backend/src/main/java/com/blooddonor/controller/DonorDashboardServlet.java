package com.blooddonor.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.buildjars.MyConnection;

@WebServlet("/DonorDashboardServlet")

public class DonorDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        System.out.println("========== DASHBOARD DETAILS ==========");

        if (session == null) {

            System.out.println("DASHBOARD SESSION: NULL");

            response.sendRedirect("http://127.0.0.1:5500/login.html");
            return;
        }

        System.out.println("DASHBOARD SESSION ID: " + session.getId());

        String email = (String) session.getAttribute("donorEmail");

        System.out.println("DASHBOARD EMAIL: " + email);

        if (email == null) {

            System.out.println("DONOR SESSION NOT FOUND");

            response.sendRedirect("http://127.0.0.1:5500/index.html");
            return;
        }

        System.out.println("DONOR SESSION FOUND");
        System.out.println("=======================================");

        String sql = "SELECT * FROM donors WHERE email=?";

        try (Connection con = MyConnection.myconn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                PrintWriter out = response.getWriter();

                if (rs.next()) {

                    out.println("<!DOCTYPE html>");
                    out.println("<html>");
                    out.println("<head>");
                    out.println("<title>Donor Dashboard | BloodCare</title>");

                    out.println("<style>");

                    out.println("body{margin:0;font-family:Arial;background:#f4f6f9;}");

                    out.println(".header{background:#c62828;color:white;padding:20px 40px;display:flex;justify-content:space-between;align-items:center;}");

                    out.println(".header h2{margin:0;}");

                    out.println(".nav a{color:white;text-decoration:none;margin-left:20px;font-weight:bold;}");

                    out.println(".container{width:80%;margin:40px auto;}");

                    out.println(".card{background:white;padding:30px;border-radius:10px;box-shadow:0 2px 10px #ccc;}");

                    out.println(".card h2{color:#c62828;}");

                    out.println(".details{line-height:2.2;font-size:17px;}");

                    out.println(".btn{display:inline-block;padding:10px 20px;background:#c62828;color:white;text-decoration:none;border-radius:5px;margin:10px 10px 0 0;}");

                    out.println(".btn:hover{background:#8e0000;}");

                    out.println("</style>");
                    out.println("</head>");
                    out.println("<body>");

                    out.println("<div class='header'>");

                    out.println("<h2>BloodCare</h2>");

                    out.println("<div class='nav'>");

                    out.println("<a href='http://127.0.0.1:5500/index.html'>Home</a>");

                    out.println("<a href='http://127.0.0.1:5500/search-donors.html'>Search Donors</a>");

                    out.println("<a href='" + request.getContextPath() + "/LogoutServlet'>Logout</a>");

                    out.println("</div>");
                    out.println("</div>");

                    out.println("<div class='container'>");
                    out.println("<div class='card'>");

                    out.println("<h2>Welcome, " + escape(rs.getString("name")) + "!</h2>");

                    out.println("<h3>Your Donor Profile</h3>");

                    out.println("<div class='details'>");

                    out.println("<b>Name:</b> " + escape(rs.getString("name")) + "<br>");

                    out.println("<b>Email:</b> " + escape(rs.getString("email")) + "<br>");

                    out.println("<b>Phone:</b> " + escape(rs.getString("phone")) + "<br>");

                    out.println("<b>Gender:</b> " + escape(rs.getString("gender")) + "<br>");

                    out.println("<b>Age:</b> " + rs.getInt("age") + "<br>");

                    out.println("<b>Blood Group:</b> " + escape(rs.getString("blood_group")) + "<br>");

                    out.println("<b>City:</b> " + escape(rs.getString("city")) + "<br>");

                    out.println("<b>Address:</b> " + escape(rs.getString("address")) + "<br>");

                    out.println("<b>Availability:</b> " + escape(rs.getString("available")) + "<br>");

                    out.println("</div>");

                    out.println("<a class='btn' href='http://127.0.0.1:5500/search-donors.html'>Search Donors</a>");

                    out.println("<a class='btn' href='" + request.getContextPath() + "/LogoutServlet'>Logout</a>");

                    out.println("</div>");
                    out.println("</div>");

                    out.println("</body>");
                    out.println("</html>");

                } else {

                    out.println("<h2>Donor profile not found!</h2>");
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println("<h2>Error loading donor dashboard.</h2>");
        }
    }

    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}