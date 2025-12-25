package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Valores en código duro
        /*
        Hard coding, often referred to as "hard-coding" or "hardcoding," is a fundamental concept in the world of software development. 
        It involves embedding specific data or values directly into the source code of an application, rather than storing them in external, 
        easily editable files or databases. 
        Link: https://www.bloomtech.com/article/what-is-hard-coding
        */
        String userOk = "admin";
        String passwordOk = "root";
        
        String user = request.getParameter("user");
        String password = request.getParameter("password");
        
        PrintWriter out = response.getWriter();
        
        if (userOk.equals(user) && passwordOk.equals(password)) {
            out.print("<h1>");
            out.print("Correct data");
            out.print("<br>User: " + user);
            out.print("<br>Password: " + password);
            out.print("</h1>");
        } else {
            response.sendError(response.SC_UNAUTHORIZED, "The credentials are incorrect");
        }
        
        out.close();
    }
}
