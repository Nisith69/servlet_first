package com.example.app.controller;

import com.example.app.dao.UserDao;
import com.example.app.model.User;
import com.example.app.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String plainPassword = req.getParameter("password");





        UserDao dao = new UserDao();

        // ❌ Email already exists
        if (dao.emailExists(email)) {
            req.setAttribute("error", "Email already registered!");
            req.getRequestDispatcher("signup.jsp").forward(req, resp);
            return;
        }

        String hashedPassword = PasswordUtil.hashPassword(plainPassword);
        User user = new User(name, email, hashedPassword);

        if (dao.saveUser(user)) {
            req.setAttribute("success", "Signup successful! Please login.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Something went wrong!");
            req.getRequestDispatcher("signup.jsp").forward(req, resp);
        }
    }
}

