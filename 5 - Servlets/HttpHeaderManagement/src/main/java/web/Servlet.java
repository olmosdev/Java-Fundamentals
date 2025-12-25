package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet("/ServletHeaders")
public class Servlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String httpMethod = request.getMethod();

        out.print("<html>");
        out.print("<head>");
        out.print("<title>HTTP Headers</title>");
        out.print("</head>");
        out.print("<body>");

        out.print("<h1>HTTP Headers</h1>");
        out.print("<br>");
        out.print("HTTP Method:" + httpMethod);

        String uri = request.getRequestURI();
        out.print("<br>");
        out.print("Requested URI:" + uri);

        // Displaying more available headers
        /*
        "refer" tells us the URI that is being used to make a request to a component. 
        The name of the component is excluded at the end. It only shows the parent reference.
        */
        out.print("<br>");
        out.print("<br>");
        Enumeration headers = request.getHeaderNames();
        while(headers.hasMoreElements()) {
            String headerName = (String) headers.nextElement(); // Doing Down Cast
            out.print("<b>" + headerName + "</b>:");
            out.print(request.getHeader(headerName));
            out.print("<br>");
        }

        out.print("</body>");
        out.print("</html>");
        out.close();
    }
}
