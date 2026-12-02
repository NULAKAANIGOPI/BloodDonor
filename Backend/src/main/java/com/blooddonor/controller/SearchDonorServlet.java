package com.blooddonor.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.buildjars.MyConnection;

@WebServlet("/SearchDonorServlet")
public class SearchDonorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String bloodGroup = request.getParameter("bloodGroup");
        String city = request.getParameter("city");

        String sql = "SELECT name, phone, blood_group, city "
                   + "FROM donors "
                   + "WHERE blood_group = ? "
                   + "AND city LIKE ? "
                   + "AND available = 'Yes'";

        try (
            Connection con = MyConnection.myconn();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, bloodGroup);
            ps.setString(2, "%" + city + "%");

            try (ResultSet rs = ps.executeQuery()) {

                StringBuilder html = new StringBuilder();

                html.append("<!DOCTYPE html>");
                html.append("<html lang='en'>");
                html.append("<head>");
                html.append("<meta charset='UTF-8'>");
                html.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
                html.append("<title>Available Donors | BloodCare</title>");

                html.append("<style>");

                html.append("*{margin:0;padding:0;box-sizing:border-box;}");

                html.append("body{font-family:Arial,sans-serif;background:#f5f6fa;color:#333;min-height:100vh;}");

                html.append(".header{background:white;padding:20px 8%;box-shadow:0 2px 10px rgba(0,0,0,0.08);}");

                html.append(".logo{font-size:28px;font-weight:bold;color:#222;text-decoration:none;}");

                html.append(".logo span{color:#c62828;}");

                html.append(".container{width:92%;max-width:1100px;margin:50px auto;background:white;padding:35px;border-radius:12px;box-shadow:0 5px 20px rgba(0,0,0,0.07);}");

                html.append("h1{text-align:center;color:#c62828;margin-bottom:12px;font-size:30px;}");

                html.append(".subtitle{text-align:center;color:#777;margin-bottom:30px;}");

                html.append(".table-wrapper{overflow-x:auto;}");

                html.append("table{width:100%;border-collapse:collapse;background:white;}");

                html.append("th{background:#c62828;color:white;padding:16px;text-align:center;font-size:15px;}");

                html.append("td{padding:15px;text-align:center;border-bottom:1px solid #eee;font-size:15px;}");

                html.append("tr:nth-child(even){background:#fff5f5;}");

                html.append("tr:hover{background:#ffe5e5;}");

                html.append(".blood{color:#c62828;font-weight:bold;}");

                html.append(".count{text-align:right;margin-top:20px;font-weight:bold;color:#444;}");

                html.append(".no-results{text-align:center;padding:25px;color:#777;font-size:17px;}");

                html.append(".buttons{text-align:center;margin-top:30px;}");

                html.append(".btn{display:inline-block;padding:12px 25px;background:#c62828;color:white;text-decoration:none;border-radius:6px;margin:5px;transition:0.3s;}");

                html.append(".btn:hover{background:#a31515;}");

                html.append(".footer{text-align:center;padding:20px;color:#777;}");

                html.append("@media(max-width:600px){.container{padding:20px 12px;margin:25px auto;}h1{font-size:23px;}th,td{padding:11px;font-size:13px;}}");

                html.append("</style>");
                html.append("</head>");

                html.append("<body>");

                html.append("<header class='header'>");
                html.append("<a class='logo' href='http://127.0.0.1:5500/index.html'>Blood<span>Care</span></a>");
                html.append("</header>");

                html.append("<div class='container'>");

                html.append("<h1>Available Blood Donors</h1>");

                html.append("<p class='subtitle'>Find voluntary blood donors near you.</p>");

                html.append("<div class='table-wrapper'>");

                html.append("<table>");

                html.append("<tr>");
                html.append("<th>Name</th>");
                html.append("<th>Phone</th>");
                html.append("<th>Blood Group</th>");
                html.append("<th>City</th>");
                html.append("</tr>");

                int count = 0;

                while (rs.next()) {

                    count++;

                    html.append("<tr>");

                    html.append("<td>")
                        .append(escape(rs.getString("name")))
                        .append("</td>");

                    html.append("<td>")
                        .append(escape(rs.getString("phone")))
                        .append("</td>");

                    html.append("<td class='blood'>")
                        .append(escape(rs.getString("blood_group")))
                        .append("</td>");

                    html.append("<td>")
                        .append(escape(rs.getString("city")))
                        .append("</td>");

                    html.append("</tr>");
                }

                html.append("</table>");
                html.append("</div>");

                if (count == 0) {
                    html.append("<div class='no-results'>");
                    html.append("No available donors found for your search.");
                    html.append("</div>");
                }

                html.append("<p class='count'>Total Available Donors: ")
                    .append(count)
                    .append("</p>");

                html.append("<div class='buttons'>");

                html.append("<a class='btn' href='http://127.0.0.1:5500/search-donors.html'>Search Again</a>");

                html.append("<a class='btn' href='http://127.0.0.1:5500/index.html'>Home</a>");

                html.append("</div>");

                html.append("</div>");

                html.append("<footer class='footer'>");
                html.append("© 2026 BloodCare | Blood Donor Management System");
                html.append("</footer>");

                html.append("</body></html>");

                response.getWriter().println(html.toString());
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Unable to search donors. Please try again.</h2>"
            );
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