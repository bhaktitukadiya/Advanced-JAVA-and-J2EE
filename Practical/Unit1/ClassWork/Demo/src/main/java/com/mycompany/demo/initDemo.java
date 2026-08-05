package com.mycompany.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/GenericDemo")
public class initDemo extends GenericServlet {

    int count=0;
    @Override
    public void init() throws ServletException {
        System.out.println("Inside the init method ...\n");
    }

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

         PrintWriter out = response.getWriter();

    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head>");
    out.println("<title>Bootstrap Servlet</title>");

    // Bootstrap CSS
    out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

    out.println("</head>");
    out.println("<body class='bg-light'>");

    out.println("<div class='container mt-5'>");
    out.println("<div class='card shadow'>");
    out.println("<div class='card-header bg-primary text-white'>");
    out.println("<h3>Generic Servlet Example</h3>");
    out.println("</div>");

    out.println("<div class='card-body'>");
    out.println("<h2 class='text-success'>Servlet run " + (count++) + " time(s)</h2>");
    out.println("<button class='btn btn-primary'>Click Me</button>");
    out.println("</div>");

    out.println("</div>");
    out.println("</div>");

    // Bootstrap JS
    out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");

    out.println("</body>");
    out.println("</html>");
    }

    @Override
    public void destroy() {
        System.out.println("Generic Servlet Destroyed...");
    }
}