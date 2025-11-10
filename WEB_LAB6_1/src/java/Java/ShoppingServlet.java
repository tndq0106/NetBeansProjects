/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Java;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author mac
 */
@WebServlet(name = "ShoppingServlet", urlPatterns = {"/ShoppingServlet"})
public class ShoppingServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ShoppingServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ShoppingServlet at " + request.getContextPath() + "</h1>");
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
        /** drop down menu*/
        List<Product> products = new ArrayList<>();
        products.add(new Product(1,"Product 1","Manufacturer 1","Country 1",4.95));
        products.add(new Product(2,"Product 2","Manufacturer 2","Country 2",6.95));
        products.add(new Product(3,"Product 3","Manufacturer 3","Country 3",6.95));
        products.add(new Product(4,"Product 4","Manufacturer 4","Country 4",3.95));
        products.add(new Product(5,"Product 5","Manufacturer 5","Country 5",4.95));
        products.add(new Product(6,"Product 6","Manufacturer 6","Country 6",2.95));
        products.add(new Product(7,"Product 7","Manufacturer 7","Country 7",4.95));
        products.add(new Product(8,"Product 8","Manufacturer 8","Country 8",2.95));
        products.add(new Product(9,"Product 9","Manufacturer 9","Country 9",5.95));
        products.add(new Product(10,"Product 10","Manufacturer 10","Country 10",3.95));
        
        request.setAttribute("products",products);

        // Forward the request to your JSP file
        request.getRequestDispatcher("Products.jsp").forward(request, response);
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
        String name = request.getParameter("name");
        String visa = request.getParameter("visa");
        String address = request.getParameter("address");
        
        request.setAttribute("name", name);
        request.getRequestDispatcher("Products.jsp").forward(request, response);
        
        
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
