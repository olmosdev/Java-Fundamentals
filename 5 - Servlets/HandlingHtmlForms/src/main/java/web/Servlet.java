package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Accessing the inputs of the html document
        String user = request.getParameter("user");
        String password = request.getParameter("password");
        String[] technologies = request.getParameterValues("technology");
        String gender = request.getParameter("gender");
        String occupation = request.getParameter("occupation");
        String[] music = request.getParameterValues("music");
        String comments = request.getParameter("comments");
        
        out.print("<html>");
        out.print("<head>");
        out.print("<title>Servlet Result</title>");
        out.print("</head>");
        out.print("<body>");
        out.print("<h1>Parameters Processed by the Servlet:</h1>");
        out.print("<table border='1'>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("User");
        out.print("</td>");
        out.print("<td>");
        out.print(user);
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Password");
        out.print("</td>");
        out.print("<td>");
        out.print(password);
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Technologies");
        out.print("</td>");
        out.print("<td>");
        for(String technology: technologies) {
            out.print(technology);
            out.print(" / ");
        }
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Gender");
        out.print("</td>");
        out.print("<td>");
        out.print(gender);
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Occupation");
        out.print("</td>");
        out.print("<td>");
        out.print(occupation);
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Favorite Dubstep Subgenre");
        out.print("</td>");
        out.print("<td>");
        // To no get java.lang.NullPointerException: Cannot read the array length because "<local11>" is null
        if(music != null) {
            for(String musicalGenres: music) {
                out.print(musicalGenres);
                out.print(" / ");
            }
        } else {
            out.print("Unselected Favorite Dubstep Subgenre");
        }
        out.print("</td>");
        out.print("</tr>");
        
        out.print("<tr>");
        out.print("<td>");
        out.print("Comments");
        out.print("</td>");
        out.print("<td>");
        out.print(comments);
        out.print("</td>");
        out.print("</tr>");
        
        out.print("</table>");
        out.print("</body>");
        out.print("</html>");
    }
}
