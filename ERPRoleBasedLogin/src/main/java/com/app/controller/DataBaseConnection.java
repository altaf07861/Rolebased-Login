package com.app.controller;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection implements ServletContextListener {

    Connection con;

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/erp","root","boot");

            sce.getServletContext().setAttribute("CONN",con);




        } catch (Exception e) {
                throw new RuntimeException(e);

        }


    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        try {
            if(!con.isClosed())
                {
                    con.close();
                }
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

    }
}
