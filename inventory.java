import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
public class Inventory extends HttpServlet {
private static Map<String, String> inventory = new HashMap<>();
protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
     response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String action = request.getParameter("action");
        String sku = request.getParameter("sku");
            if ("add".equals(action)) {
            String name = request.getParameter("name");
            String category = request.getParameter("category");
            String quantity = request.getParameter("quantity");
            String supplier = request.getParameter("supplier");
            String price = request.getParameter("price");
            String location = request.getParameter("location");
            if (inventory.containsKey(sku)) {
                out.println("<h3 style='color:red'>Item with SKU " + sku + " already exists!</h3>");
            } else {
                inventory.put(sku, name);
                out.println("<h3>Item Added Successfully ✅</h3>");
                out.println("<p>Product: " + name + " | Quantity: " + quantity + " | Price: " + price + "</p>");
            }
        } else if ("update".equals(action)) {
            if (inventory.containsKey(sku)) {
                String quantity = request.getParameter("quantity");
                String price = request.getParameter("price");
                out.println("<h3>Item Updated Successfully ✅</h3>");
                out.println("<p>SKU: " + sku + " | New Quantity: " + quantity + " | New Price: " + price + "</p>");
            } else {
                out.println("<h3 style='color:red'>Item with SKU " + sku + " not found ❌</h3>");
            }
        } else if ("delete".equals(action)) {
            if (inventory.containsKey(sku)) {
                inventory.remove(sku);
                out.println("<h3>Item Deleted Successfully 🗑️</h3>");
                out.println("<p>SKU: " + sku + " removed from inventory.</p>");
            } else {
                out.println("<h3 style='color:red'>Item with SKU " + sku + " not found ❌</h3>");
            }
        } else {
            out.println("<h3 style='color:red'>Invalid action</h3>");
        }
        out.println("<br><a href='inventory.html'>Go Back</a>");
    }
}