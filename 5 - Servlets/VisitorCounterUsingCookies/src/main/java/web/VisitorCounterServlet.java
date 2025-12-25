package web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "VisitorCounterServlet", urlPatterns = {"/VisitorCounterServlet"})
public class VisitorCounterServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Getting all cookies
        Cookie[] cookies = request.getCookies();
        int counter = 0;
        // Searching for Cookie "visitorCounter"
        if (cookies != null) {
            for (Cookie cookie: cookies) {
                if ("visitorCounter".equals(cookie.getName())) {
                    counter = Integer.parseInt(cookie.getValue());
                }
            }
        }
        
        // Incrementing the visit counter
        counter++;
        
        // Updating counter
        Cookie cookie = new Cookie("visitorCounter", Integer.toString(counter));
        cookie.setMaxAge(3600); // Cookie expiration: 1 hour
        response.addCookie(cookie);
        
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet VisitorCounterServlet using Cookies</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet VisitorCounterServlet at " + request.getContextPath() + "</h1>");
            out.println("<h1>Number of visits: " + counter + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
