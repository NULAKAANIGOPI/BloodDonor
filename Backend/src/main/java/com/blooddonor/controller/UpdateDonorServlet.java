package com.blooddonor.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.buildjars.MyConnection;

@WebServlet("/UpdateDonorServlet")
public class UpdateDonorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("adminEmail") == null) {

            response.sendRedirect(
                "http://127.0.0.1:5500/admin-login.html"
            );
            return;
        }

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String gender = request.getParameter("gender");
            int age = Integer.parseInt(request.getParameter("age"));
            String bloodGroup = request.getParameter("bloodGroup");
            String city = request.getParameter("city");
            String address = request.getParameter("address");
            String available = request.getParameter("available");

            String sql = "UPDATE donors SET name=?, email=?, phone=?, "
                       + "gender=?, age=?, blood_group=?, city=?, "
                       + "address=?, available=? WHERE id=?";

            try (
                Connection con = MyConnection.myconn();
                PreparedStatement ps = con.prepareStatement(sql)
            ) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, gender);
                ps.setInt(5, age);
                ps.setString(6, bloodGroup);
                ps.setString(7, city);
                ps.setString(8, address);
                ps.setString(9, available);
                ps.setInt(10, id);

                int result = ps.executeUpdate();

                if (result > 0) {

                    response.sendRedirect(
                        request.getContextPath() + "/GetDonorServlet?status=updated"
                    );

                } else {

                    response.getWriter().println(
                        "<h2>Donor not found. Update failed!</h2>"
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                "<h2>Unable to update donor details!</h2>"
            );

            response.getWriter().println(
                "<p>Please check whether the email already exists.</p>"
            );

            response.getWriter().println(
                "<a href='" + request.getContextPath()
                + "/GetDonorServlet'>Back to Donor List</a>"
            );
        }
    }
}
