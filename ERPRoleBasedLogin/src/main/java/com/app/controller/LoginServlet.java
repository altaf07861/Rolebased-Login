package com.app.controller;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    Connection con;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        con=(Connection) config.getServletContext().getAttribute("CONN");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username=req.getParameter("username");
        String password=req.getParameter("password");

        try
        {
            PreparedStatement ps=con.prepareStatement("select u.name, r.roletype from userinfo u inner join role_info r on u.roleid=r.roleid where u.email=? and u.password=?  ");
            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            if (rs.next())
                {
                    String name=rs.getString("name");
                    String role=rs.getString("roletype");

                    HttpSession  session=req.getSession();
                    session.setAttribute("user",name);
                    //session.setAttribute("role",role);

                    if("admin".equals(role))
                        {
                            resp.sendRedirect("adminPage.jsp");
                        }
                    else {
                        resp.sendRedirect("userPage.jsp");
                    }
                }
            else {
                resp.sendRedirect("index.jsp?msg=invalid");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
