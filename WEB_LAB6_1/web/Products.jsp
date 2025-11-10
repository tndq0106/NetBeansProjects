<%-- 
    Document   : products
    Created on : 25-Apr-2023, 12:18:07
    Author     : mac
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
        <h1 style="text-align: center">Hi <%= request.getAttribute("name") %> </h1>
        <h2 style="text-align: center">Please select our product and its quantity</h2>
        <hr>
        <form method="post" action="./ShoppingServlet">
        <label for="products">Product:</label>
        <select name="product" id="product">
            <c:forEach var="product" items="${products}">
                <option value="${product.id}"> ${product.product}|${product.manu}|${product.country}|${product.price}</option>
            </c:forEach>
            
        </select>
        <label for="qnumber">Quantity:</label>
        <input type="number" min="1" id="qnumber" name="qnumber">
        <input type="submit" name="checkout" value="Add to cart">
        
        </form>
    </body>
</html>
