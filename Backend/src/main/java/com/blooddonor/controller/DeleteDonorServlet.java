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

@WebServlet("/DeleteDonorServlet")
public class DeleteDonorServlet extends HttpServlet {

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

            String sql = "DELETE FROM donors WHERE id=?";

            try (
                Connection con = MyConnection.myconn();
                PreparedStatement ps = con.prepareStatement(sql)
            ) {

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {

                    response.sendRedirect(
                        request.getContextPath() + "/GetDonorServlet?status=deleted"
                    );

                } else {

                    response.getWriter().println(
                        "<h2>Donor not found!</h2>"
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Unable to delete donor!</h2>"
            );
        }
    }
}
