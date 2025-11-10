/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

/**
 *
 * @author mac
 */
@WebServlet("/RegisterCourse")
public class RegisterCourse extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterCourse() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher rd = request.getRequestDispatcher("RegisterForm.jsp");
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		String[] values = request.getParameterValues("check");
		 try {
	         out.println("<!DOCTYPE html>");
	         out.println("<html><head>");
	         out.println("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>");
	         out.println("<title>Welcome!</title></head>");
	         out.println("<body  style=\"background-color:#fff8dc;\">");
	         out.println("<h1 style=\"text-align:center;\">Reading Register Form \r\n"+ "</h1>");
	         out.println("<p><b>First Name:</b>"+ request.getParameter("name")+"</p>");
	         out.println("<p><b>ID:</b>"+ request.getParameter("id")+"</p>");
	         out.println("<p><b>Email:</b>"+ request.getParameter("email")+"</p>");
	         out.println(" <p><b>Gender:</b>"+ request.getParameter("gender")+"</p>");
	         out.println(" <p><b>Study at:</b>"+ request.getParameter("field")+"</p>");
	         out.println("<p><b>Subject:</b></p>");
	         
                 for(String temp : values) {
	        	 out.print("<li>"+ temp + "</li>");
	         }
	         out.println(" <p><b>Comments:</b>"+ request.getParameter("textarea")+"</p>");
	       
	         out.println("</body>");
	         out.println("</html>");
	      } finally {
	         out.close();  
	      }
	}

}

