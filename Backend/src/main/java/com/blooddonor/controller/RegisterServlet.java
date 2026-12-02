package com.blooddonor.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.blooddonor.model.Donor;
import com.blooddonor.dao.DonorDAO;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String phone = request.getParameter("phone");
            String gender = request.getParameter("gender");

            int age = Integer.parseInt(request.getParameter("age"));

            String bloodGroup = request.getParameter("bloodGroup");
            String city = request.getParameter("city");
            String address = request.getParameter("address");

            Donor d = new Donor();

            d.setName(name);
            d.setEmail(email);
            d.setPassword(password);
            d.setPhone(phone);
            d.setGender(gender);
            d.setAge(age);
            d.setBloodGroup(bloodGroup);
            d.setCity(city);
            d.setAddress(address);

            DonorDAO dao = new DonorDAO();

            if (dao.registerDonor(d)) {

                response.sendRedirect(
                    "http://localhost:5500/index.html"
                );

            } else {

                response.getWriter().println(
                    "<h2>Registration Failed!</h2>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error: Please check your registration details.</h2>"
            );
        }
    }
}