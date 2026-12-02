package com.blooddonor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.buildjars.MyConnection;
import com.blooddonor.model.Donor;

public class DonorDAO {

    public boolean registerDonor(Donor d) {

        String sql = "INSERT INTO donors "
                + "(name, email, password, phone, gender, age, "
                + "blood_group, city, address) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = MyConnection.myconn()) {

            if (con == null) {
                System.out.println("Database connection is NULL!");
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, d.getName());
                ps.setString(2, d.getEmail());
                ps.setString(3, d.getPassword());
                ps.setString(4, d.getPhone());
                ps.setString(5, d.getGender());
                ps.setInt(6, d.getAge());
                ps.setString(7, d.getBloodGroup());
                ps.setString(8, d.getCity());
                ps.setString(9, d.getAddress());

                int result = ps.executeUpdate();

                System.out.println("Registration result: " + result);

                return result > 0;
            }

        } catch (Exception e) {
            System.out.println("Registration Database Error:");
            e.printStackTrace();
            return false;
        }
    }

    public boolean loginDonor(String email, String password) {

        String sql = "SELECT * FROM donors WHERE email=? AND password=?";

        try (Connection con = MyConnection.myconn()) {

            if (con == null) {
                System.out.println("Database connection is NULL!");
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (Exception e) {
            System.out.println("Login Database Error:");
            e.printStackTrace();
            return false;
        }
    }
}