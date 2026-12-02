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

@WebServlet("/EditDonorServlet")
public class EditDonorServlet extends HttpServlet {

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

        String idValue = request.getParameter("id");

        int id;

        try {
            id = Integer.parseInt(idValue);
        } catch (Exception e) {
            response.sendRedirect(
                request.getContextPath() + "/GetDonorServlet"
            );
            return;
        }

        String sql = "SELECT * FROM donors WHERE id=?";

        try (
            Connection con = MyConnection.myconn();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    out.println("<h2>Donor not found!</h2>");
                    return;
                }

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Edit Donor</title>");

                out.println("<style>");
                out.println("body{font-family:Arial;background:#f4f4f4;padding:30px;}");
                out.println(".container{max-width:550px;margin:auto;background:white;padding:30px;border-radius:10px;}");
                out.println("h2{text-align:center;color:#c62828;}");
                out.println("label{display:block;margin-top:15px;font-weight:bold;}");
                out.println("input,select,textarea{width:100%;padding:10px;margin-top:7px;box-sizing:border-box;border:1px solid #ccc;border-radius:5px;}");
                out.println("button{width:100%;padding:12px;margin-top:20px;background:#c62828;color:white;border:none;border-radius:5px;cursor:pointer;}");
                out.println(".back{display:block;text-align:center;margin-top:15px;}");
                out.println("</style>");

                out.println("</head>");
                out.println("<body>");

                out.println("<div class='container'>");

                out.println("<h2>Edit Donor Details</h2>");

                out.println("<form action='"
                    + request.getContextPath()
                    + "/UpdateDonorServlet' method='post'>");

                out.println("<input type='hidden' name='id' value='"
                    + rs.getInt("id") + "'>");

                out.println("<label>Full Name</label>");
                out.println("<input type='text' name='name' value='"
                    + escape(rs.getString("name")) + "' required>");

                out.println("<label>Email</label>");
                out.println("<input type='email' name='email' value='"
                    + escape(rs.getString("email")) + "' required>");

                out.println("<label>Phone</label>");
                out.println("<input type='text' name='phone' value='"
                    + escape(rs.getString("phone")) + "' required>");

                out.println("<label>Gender</label>");
                out.println("<select name='gender' required>");

                String gender = rs.getString("gender");

                out.println("<option value='Male' "
                    + ("Male".equals(gender) ? "selected" : "")
                    + ">Male</option>");

                out.println("<option value='Female' "
                    + ("Female".equals(gender) ? "selected" : "")
                    + ">Female</option>");

                out.println("<option value='Other' "
                    + ("Other".equals(gender) ? "selected" : "")
                    + ">Other</option>");

                out.println("</select>");

                out.println("<label>Age</label>");
                out.println("<input type='number' name='age' min='18' max='65' value='"
                    + rs.getInt("age") + "' required>");

                out.println("<label>Blood Group</label>");
                out.println("<select name='bloodGroup' required>");

                String bloodGroup = rs.getString("blood_group");

                String[] groups = {
                    "A+", "A-", "B+", "B-",
                    "AB+", "AB-", "O+", "O-"
                };

                for (String group : groups) {

                    out.println("<option value='" + group + "' "
                        + (group.equals(bloodGroup) ? "selected" : "")
                        + ">" + group + "</option>");
                }

                out.println("</select>");

                out.println("<label>City</label>");
                out.println("<input type='text' name='city' value='"
                    + escape(rs.getString("city")) + "' required>");

                out.println("<label>Address</label>");
                out.println("<textarea name='address' required>"
                    + escape(rs.getString("address"))
                    + "</textarea>");

                out.println("<label>Availability</label>");
                out.println("<select name='available'>");

                String available = rs.getString("available");

                out.println("<option value='Yes' "
                    + ("Yes".equals(available) ? "selected" : "")
                    + ">Yes</option>");

                out.println("<option value='No' "
                    + ("No".equals(available) ? "selected" : "")
                    + ">No</option>");

                out.println("</select>");

                out.println("<button type='submit'>Update Donor</button>");

                out.println("</form>");

                out.println("<a class='back' href='"
                    + request.getContextPath()
                    + "/GetDonorServlet'>Back to Donor List</a>");

                out.println("</div>");

                out.println("</body>");
                out.println("</html>");
            }

        } catch (Exception e) {

            e.printStackTrace();

            out.println("<h2>Unable to load donor details!</h2>");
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
