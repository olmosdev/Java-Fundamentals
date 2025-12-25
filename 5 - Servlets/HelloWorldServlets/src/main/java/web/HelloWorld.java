package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

// To recognize this servlet from the browser
@WebServlet("/HelloWorld")
public class HelloWorld extends HttpServlet {
    /* 
        What method will process this servlet? GET Request = doGet()
        doGet() is already previously defined in the parent class. You need to overwrite it.
        GlassFish is responsible for calling this method.
        Stop GlassFish before doing "Clean and Build"
        .war = Web Archive File
    */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("Hey. I'm showing this message from Servlets");
    }
}
