package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@WebServlet(name = "HourServlet", urlPatterns = {"/HourServlet"})
public class HourServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("refresh", "1");
        
        // https://docs.oracle.com/en/java/javase/13/docs/api/java.base/java/text/SimpleDateFormat.html
        LocalTime currentHour = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("'Hour updated' HH:mm:ss");
        String formattedHour = currentHour.format(formatter);
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Time Update</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>" + formattedHour + "</h1>");
            out.println("</body>");
            out.println("</html>");

        }
    }
}
