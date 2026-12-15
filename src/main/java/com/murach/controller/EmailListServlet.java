package com.murach.controller;

import com.murach.DAO.UserDB;
import com.murach.business.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        String url = "/index.jsp";
        String message;
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.jsp";
        } else {
            String email = request.getParameter("inputEmail");
            String lastName = request.getParameter("inputLastName");
            String firstName = request.getParameter("inputFirstName");

            if (!UserDB.checkEmail(email)) {
                User user = new User();
                user.setEmail(email);
                user.setLastName(lastName);
                user.setFirstName(firstName);

                UserDB.insert(user);
                url = "/thanks.jsp";

                request.setAttribute("user", UserDB.selectUser(email));
            } else {
                message = "Email already exists";
                request.setAttribute("message", message);
            }
        }

        getServletContext().getRequestDispatcher(url)
                .forward(request, response);
    }
}
