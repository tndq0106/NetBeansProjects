/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class GetInfo
 */
@WebServlet("/GetInfor")
public class GetInfor extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetInfor() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher rd = request.getRequestDispatcher("PersonalInformation.jsp");
		rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = response.getWriter();
		
		 try {
	         out.println("<!DOCTYPE html>");
	         out.println("<html><head>");
	         out.println("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>");
	         out.println("<title>Welcome!</title></head>");
	         out.println("<body  style=\"background-color:#fff8dc;\">");
	         out.println("<h1 style=\"text-align:center;\">Reading Personal Infomation\r\n"+ "</h1>");
	         out.println(" <table style=\"margin-left: auto;margin-right: auto;\" width=\"400\" border=\"1\" cellpadding=\"5\" >");
	         out.println("<tr>");
	         out.println("<td>ID " + "</td>");
	         out.println("<td>" + request.getParameter("id") +"</td>");
	         out.println("</tr>");
	         out.println("<td>Name " + "</td>");
	         out.println("<td>" + request.getParameter("name") +"</td>");
	         out.println("</tr>");
	         out.println("<td>Gender " + "</td>");
	         out.println("<td>" + request.getParameter("gender") +"</td>");
	         out.println("</tr>");
	         out.println("<td>Major " + "</td>");
	         out.println("<td>" + request.getParameter("major") +"</td>");
	         out.println("</tr>");
	         out.println("<td>Interesting Field " + "</td>");
	         out.println("<td>" + request.getParameter("textarea") +"</td>");
	         out.println("</tr>");
	         out.println("</table>");
	         out.println("</body>");
	         out.println("</html>");
	      } finally {
	         out.close();  // Always close the output writer
	      }
	}

}

