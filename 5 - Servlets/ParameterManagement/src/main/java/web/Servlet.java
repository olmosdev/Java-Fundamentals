package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String user = request.getParameter("user");
        String password = request.getParameter("password");
        
        // In this case, those variables will be printed in the GlassFish console and not in the standard console
        System.out.println("user = " + user);
        System.out.println("password = " + password);
        
        PrintWriter out = response.getWriter();
        out.print("<html>");
        out.print("<body>");
        out.print("The user parameter is: " + user);
        out.print("<br/>");
        out.print("The password parameter is: " + password);
        out.print("</body>");
        out.print("</html>");
        out.close();
    }
}
