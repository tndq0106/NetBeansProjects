<%-- 
    Document   : products
    Created on : 09-May-2023, 10:49:10
    Author     : mac
--%>


<%@ page import="Java.AccountBean" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="Java.Product" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Company's Product</title>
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
<h2>Hi
    <jsp:getProperty name="acc" property="name"/>
</h2>
<hr>
<!------------------------------------------------------------------>
<%
    ArrayList<Product> demoList = new ArrayList<>();
    for (int i = 1; i < 10; i++) {
        demoList.add(new Product("Product " + i, "Manufacturer " + i, "Country " + i, i * 1.25));
    }
%>
<!------------------------------------------------------------------>
<form method="post" action="ShoppingServlet">
    <table align="center">
        <tr>
            <td><b>Product: </b></td>
            <td>
                <label>
                    <select name="item">
                        <%
                            for (Product i : demoList) {
                                out.println("<option value=\"" + i + "\">" + i + "</option>");
                            }
                        %>
                    </select>
                </label>
            </td>
            <td><b>Quantity:</b></td>
            <td><label><input type="text" name="quantity" size="4" value="1"></label></td>
            <td><input type="submit" name="submit" value="Add to cart"></td>
        </tr>
    </table>
</form>

<%
    Map inventory = (Map) request.getAttribute("inventory");
    System.out.println(inventory);
    if (inventory != null){
        out.println("<table align=\"center\">");
        out.println("<tr style='background-color: yellow;'><th>PRODUCT</th><th>MANUFACTURER</th><th>MADE IN</th><th>PRICE</th><th>QUANTITY</th><th></th></tr>");
        for (Object obj : inventory.keySet()){
            Product item = (Product) obj;
            out.println("<form method=\"post\" action=\"ShoppingServlet\">");
            out.println("<input type=\"hidden\" name=\"productDelete\" value=\""+item.getProduct()+"\"/>");
            out.println("<tr>");
            out.println("<td>"+item.getProduct()+"</td>");
            out.println("<td>"+item.getManufacturer()+"</td>");
            out.println("<td>"+item.getMadeIn()+"</td>");
            out.println("<td>"+item.getPrice()+"</td>");
            out.println("<td>"+inventory.get(item)+"</td>");
            out.println("<td>");
            out.println("<input type=\"submit\" name=\"submit\" value=\"Delete\"/>");
            out.println("</td>");
            out.println("</tr></form>");
        }
        out.println("</table>");
    }
%>
<br>
<form method="post" action="ShoppingServlet">
<input type="submit" name="checkout" value="Check out">
</form>

</body>
</html>
