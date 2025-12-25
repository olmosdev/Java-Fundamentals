package web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "ExcelServletGeneration", urlPatterns = {"/ExcelServletGeneration"})
public class ExcelServletGeneration extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.ms-excel");
        // Use Apache POI to use excel more professionally (https://poi.apache.org/)
        response.setHeader("Content-Disposition", "attachment;filename=excelexample.xls");
        
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-store");
        response.setDateHeader("Expires", -1);
        
        try (PrintWriter out = response.getWriter()) {
            out.println("\tValues");
            out.println("\t1");
            out.println("\t2");
            out.println("Total\t=SUMA(B2:B3)");
        }
    }
}
