/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author mac
 */
@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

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
            out.println("<title>Servlet LoginServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginServlet at " + request.getContextPath() + "</h1>");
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
        String user = request.getParameter("user");
		String pwd = request.getParameter("pwd");
		
		boolean isuser = user != null && user.trim().length()>0;
		boolean ispwd = pwd != null && pwd.trim().length()>0;
		
		String encryptedUname = null, encryptedPass = null;
		try {
			CookieCrypto  aes_encryption = new CookieCrypto();
			aes_encryption.init();
//			encryptedUname = aes_encryption.encrypt(user);
			encryptedPass = aes_encryption.encrypt(pwd);
			
			
		} catch (Exception e) {}
		
		
		if (isuser && ispwd) {
			HttpSession ss= request.getSession(true);
			ss.setAttribute("currentUser", user);
			
			Cookie userCookie = new Cookie("userCookie",user);
			Cookie pwdCookie = new Cookie("pwdCookie",encryptedPass);
			userCookie.setMaxAge(30*60);
			pwdCookie.setMaxAge(30*60);
			response.addCookie(userCookie);
			response.addCookie(pwdCookie);
			response.sendRedirect("loginsuccess.jsp");
			}else{
				RequestDispatcher rd = getServletContext().getRequestDispatcher("login.html");
				PrintWriter out= response.getWriter();
				out.println("<font color=red>Either user name or password is wrong.</font><br>");
				rd.include(request, response);
			}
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
