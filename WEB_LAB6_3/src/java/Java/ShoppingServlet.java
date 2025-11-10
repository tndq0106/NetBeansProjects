/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Java;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ShoppingServlet", urlPatterns = "/ShoppingServlet")
public class ShoppingServlet extends HttpServlet {
    private AccountBean acc; 
    private Map<Product, Integer> inventory = new HashMap<>();

    private Product parseFromString(String str){
        Product item = new Product();
        String[] parts = str.split("-");
        item.setProduct(parts[0].trim());
        item.setManufacturer(parts[1].trim());
        item.setMadeIn(parts[2].trim());
        item.setPrice(Double.valueOf(parts[3].trim()));
        return item;
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("utf-8");
        //-------------------Handle Account Request----------------------

       
        if (this.acc == null){
            acc = new AccountBean();
            acc.setName(request.getParameter("name"));
            acc.setVisa(request.getParameter("visa"));
            acc.setAddress(request.getParameter("address"));
            
            System.out.println("tt");
        } 
        

        request.setAttribute("acc",acc);
        System.out.println(acc);
       
        
       
        
        //-------------------Handle Product Request----------------------
        String itemStr = request.getParameter("item");
        String quantity = request.getParameter("quantity");
//        System.out.println("Product: " + itemStr);
//        System.out.println("Quantity: " + quantity);

        if (itemStr != null && quantity != null){
            Product item = parseFromString(itemStr);
            Integer quantityInt = Integer.valueOf(quantity);

            inventory.put(item, inventory.getOrDefault(item, 0) + quantityInt);
        }

        request.setAttribute("inventory", inventory);
        //-------------------Handle Product Delete----------------------
        String deleteItemStr = request.getParameter("productDelete");
        System.out.println("ItemStrDelete: "+ deleteItemStr);
        Product deleteItem = null;
        if (deleteItemStr != null) {
            for (Product item : inventory.keySet()){
                if (item.getProduct().equals(deleteItemStr)){
                    deleteItem = item;
                    break;
                }
            }
            if (deleteItem != null){
                inventory.remove(deleteItem);
            }
        }

        System.out.println("Item Deleted: " + deleteItem);
        request.setAttribute("inventory", inventory);

        //-----------------------ForwardToProduct---------------------
//      
        if (request.getParameter("checkout") == null && request.getParameter("logout") == null){
            RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/products.jsp");
            dispatcher.forward(request, response);

        } 
        if(request.getParameter("checkout") != null && request.getParameter("logout") == null) {
            RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/checkout.jsp");
            dispatcher.forward(request, response);
        }
        
        if(request.getParameter("logout") != null){
            RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/account.jsp");
            dispatcher.forward(request, response);
            this.acc = null;
            this.inventory = new HashMap<>();
            }
        
    }   
            
    

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
       
    }
}
