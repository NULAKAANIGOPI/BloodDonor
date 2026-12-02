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

@WebServlet("/GetDonorServlet")
public class GetDonorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("adminEmail") == null) {

            response.sendRedirect(
                "http://127.0.0.1:5500/admin-login.html"
            );
            return;
        }

        String sql = "SELECT id, name, email, phone, gender, age, "
                   + "blood_group, city, available FROM donors";

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Registered Donors</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#f4f4f4;padding:25px;}");
        out.println("h1{text-align:center;color:#c62828;}");
        out.println("table{width:100%;border-collapse:collapse;background:white;}");
        out.println("th,td{padding:12px;border:1px solid #ddd;text-align:center;}");
        out.println("th{background:#c62828;color:white;}");
        out.println("tr:nth-child(even){background:#f2f2f2;}");
        out.println(".edit{background:#1976d2;color:white;padding:7px 12px;text-decoration:none;border-radius:5px;}");
        out.println(".delete{background:#d32f2f;color:white;padding:7px 12px;border:none;border-radius:5px;cursor:pointer;}");
        out.println(".back{display:inline-block;background:#c62828;color:white;padding:10px 18px;text-decoration:none;border-radius:5px;margin-bottom:15px;}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Registered Blood Donors</h1>");

        out.println("<a class='back' href='http://127.0.0.1:5500/admin-dashboard.html'>Back to Dashboard</a>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Gender</th>");
        out.println("<th>Age</th>");
        out.println("<th>Blood Group</th>");
        out.println("<th>City</th>");
        out.println("<th>Availability</th>");
        out.println("<th>Actions</th>");
        out.println("</tr>");

        int count = 0;

        try (
            Connection con = MyConnection.myconn();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                count++;

                int id = rs.getInt("id");

                out.println("<tr>");

                out.println("<td>" + id + "</td>");
                out.println("<td>" + escape(rs.getString("name")) + "</td>");
                out.println("<td>" + escape(rs.getString("email")) + "</td>");
                out.println("<td>" + escape(rs.getString("phone")) + "</td>");
                out.println("<td>" + escape(rs.getString("gender")) + "</td>");
                out.println("<td>" + rs.getInt("age") + "</td>");
                out.println("<td>" + escape(rs.getString("blood_group")) + "</td>");
                out.println("<td>" + escape(rs.getString("city")) + "</td>");
                out.println("<td>" + escape(rs.getString("available")) + "</td>");

                out.println("<td>");

                out.println("<a class='edit' href='" 
                    + request.getContextPath()
                    + "/EditDonorServlet?id=" + id
                    + "'>Edit</a>");

                out.println("&nbsp;");

                out.println("<form action='"
                    + request.getContextPath()
                    + "/DeleteDonorServlet' method='post' "
                    + "style='display:inline;' "
                    + "onsubmit=\"return confirm('Are you sure you want to delete this donor?');\">");

                out.println("<input type='hidden' name='id' value='" + id + "'>");

                out.println("<button class='delete' type='submit'>Delete</button>");

                out.println("</form>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<h3>Total Registered Donors: " + count + "</h3>");

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Unable to load donor list!</h2>");
        }

        out.println("</body>");
        out.println("</html>");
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
