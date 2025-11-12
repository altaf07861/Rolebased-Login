package com.app.controller;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    Connection con;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);

        con=(Connection) config.getServletContext().getAttribute("CONN");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String name=req.getParameter("name");
        String email=req.getParameter("email");
        String password=req.getParameter("password");

        final int roleid=1;

        try
        {
            PreparedStatement ps=con.prepareStatement("insert into userinfo(name,email,password,roleid) values(?,?,?,?)");
            ps.setString(1,name);
            ps.setString(2,email);
            ps.setString(3,password);
            ps.setInt(4,roleid);

            int a=ps.executeUpdate();

            if(a>0)
                {
                    resp.sendRedirect("index.jsp?msg=Success");
                }
            else {
                    resp.sendRedirect("signup.jsp?msg=error");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
