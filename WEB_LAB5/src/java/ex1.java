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

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Exercise1
 */
@WebServlet("/ex1")
public class ex1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ex1() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		boolean cookie = true ;
		Cookie[] ck = request.getCookies();
 
		if (ck != null) {
			for(Cookie c: ck){
				if((c.getName().equals("user"))&& c.getValue().equals("yes")){
					cookie = false;
					break;
				}
			}
		}
 
		String xyz;
		response.setContentType("text/html");    
		HttpSession session = request.getSession();
		String heading;
		Integer accessCount =(Integer)session.getAttribute("accessCount");
                
		if (accessCount == null ){
			Cookie rvc = new Cookie("user", "yes");
			rvc.setMaxAge(60*60*24*365);
			response.addCookie(rvc);
			xyz = "Welcome to my website";
			accessCount = new Integer(0);    
		}
		else {
			xyz = "Welcome back";
			accessCount = new Integer(accessCount.intValue() + 1);
                }
			
                session.setAttribute("accessCount", accessCount);
		PrintWriter out = response.getWriter();
		request.setCharacterEncoding("UTF-8");
		out.println("<!DOCTYPE html>\n" +
				"<html>\n" +
				"<head><title>Cookies</title></head>\n" +
				"<body style=\"background-color:#fff8dc; text-align:center\">\n"+
				"<div>"+"<h1>"+xyz+ "</h1><br>"+
				"<div>"+"<h4 style = \"font-weight:500\"> Count: "+accessCount+ "</h4><br>"
				
				);
 
 
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}