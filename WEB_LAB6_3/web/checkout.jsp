<%-- 
    Document   : checkout
    Created on : 09-May-2023, 10:49:48
    Author     : mac
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Map" %>
<%@ page import="Java.AccountBean" %>
<%@ page import="Java.Product" %>


<html>
<head>
    <title>Check Out</title>
    <style>
        table {
            font-family: arial, sans-serif;
            border-collapse: collapse;
            width: 100%;
        }

        td, th {
            
            text-align: left;
            padding: 8px;
        }

        
    </style>
</head>
<body style="text-align: center">
<jsp:useBean id="acc" scope="session" class="Java.AccountBean"/>
<h3>Customer: <jsp:getProperty name="acc" property="name"/></h3>
<h3>VISA: <jsp:getProperty name="acc" property="visa"/></h3>
<h3>ADDRESS: <jsp:getProperty name="acc" property="address"/></h3>
<!--
<h3>Customer:<%= request.getParameter("name")%></h3>
<h3>VISA: <%= request.getParameter("visa")%></h3>
<h3>ADDRESS: <%= request.getParameter("address")%></h3>-->

<h3>Product List</h3>
<%
    Map inventory = (Map) request.getAttribute("inventory");  
    System.out.println(inventory);
    Double total = 0.0;
    if (inventory != null){
        out.println("<table align=\"center\">");
        out.println("<tr style='background-color: yellow;'><th>PRODUCT</th><th>MANUFACTURER</th><th>MADE IN</th><th>PRICE</th><th>QUANTITY</th><th>SUBTOTAL</th></tr>");
        for (Object obj : inventory.keySet()){
            Product item = (Product) obj;
            Double subtotal = item.getPrice() * (Integer) inventory.get(item);
            total += subtotal;
            out.println("<form method=\"post\" action=\"ShoppingServlet\">");
            out.println("<input type=\"hidden\" name=\"productDelete\" value=\""+item.getProduct()+"\"/>");
            out.println("<tr>");
            out.println("<td>"+item.getProduct()+"</td>");
            out.println("<td>"+item.getManufacturer()+"</td>");
            out.println("<td>"+item.getMadeIn()+"</td>");
            out.println("<td>"+item.getPrice()+"</td>");
            out.println("<td>"+inventory.get(item)+"</td>");
            out.println("<td>");
            out.println(subtotal);
            out.println("</td>");
            out.println("</tr></form>");
        }
        out.println("<tr>");
        out.println("<td></td>");
        out.println("<td></td>");
        out.println("<td></td>");
        out.println("<td></td>");
        out.println("<td><b>TOTAL</b></td>");
        out.println("<td>"+total+"</td>");
        out.println("</tr>");
        out.println("</table>");
    }
%>
<a style="display: block; text-align: center; font-size: 20px;" href="ShoppingServlet">Shop some more!</a>
<form method="post" action="ShoppingServlet">
    <input type="submit" name="logout" value="log out">
</form>
</body>
</html>
