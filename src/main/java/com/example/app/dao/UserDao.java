package com.example.app.dao;

import com.example.app.model.User;
import com.example.app.util.DBUtil;
import com.example.app.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDao {

    // =========================
    // SIGNUP (NO CHANGE)
    // =========================
    public boolean saveUser(User user) {
        boolean status = false;
        String sql = "INSERT INTO users(name, email, password) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // =========================
    // GET HASHED PASSWORD
    // =========================
    private String getHashedPasswordByEmail(String email) {

        String sql = "SELECT password FROM users WHERE email=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // =========================
    // LOGIN (UPDATED)
    // =========================
    public boolean validateUser(String email, String plainPassword) {

        String hashedPassword = getHashedPasswordByEmail(email);

        if (hashedPassword == null) {
            return false; // email not found
        }

        return PasswordUtil.checkPassword(plainPassword, hashedPassword);
    }


    public boolean emailExists(String email) {

        String sql = "SELECT 1 FROM users WHERE email=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
