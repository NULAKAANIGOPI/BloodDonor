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

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("donorEmail") == null) {
            response.getWriter().println("<h2>Please login first!</h2>");
            return;
        }

        String email = (String) session.getAttribute("donorEmail");

        String phone = request.getParameter("phone");
        String gender = request.getParameter("gender");
        String age = request.getParameter("age");
        String bloodGroup = request.getParameter("bloodGroup");
        String city = request.getParameter("city");
        String address = request.getParameter("address");
        String available = request.getParameter("available");

        String sql = "UPDATE donors SET phone=?, gender=?, age=?, "
                + "blood_group=?, city=?, address=?, available=? "
                + "WHERE email=?";

        try (Connection con = MyConnection.myconn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, gender);
            ps.setInt(3, Integer.parseInt(age));
            ps.setString(4, bloodGroup);
            ps.setString(5, city);
            ps.setString(6, address);
            ps.setString(7, available);
            ps.setString(8, email);

            int result = ps.executeUpdate();

            if (result > 0) {
                response.getWriter().println(
                    "<h2>Profile Updated Successfully!</h2>");
            } else {
                response.getWriter().println(
                    "<h2>Profile Not Updated!</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(
                "<h2>Error Updating Profile!</h2>");
        }
    }
}
