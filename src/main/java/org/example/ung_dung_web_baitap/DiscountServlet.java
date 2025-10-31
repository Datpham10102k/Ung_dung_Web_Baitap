package org.example.ung_dung_web_baitap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

@WebServlet(name = "DiscountServlet", value = "/display-discount")
public class DiscountServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        double discountPercent = Double.parseDouble(request.getParameter("discountPercent"));

        double discountAmount = price * discountPercent * 0.01;
        double discountPrice = price - discountAmount;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h3>Discount Calculation Result</h3>");
        out.println("Product Description: " + description + "<br>");
        out.println("List Price: $" + price + "<br>");
        out.println("Discount Percent: " + discountPercent + "%<br>");
        out.println("Discount Amount: $" + discountAmount + "<br>");
        out.println("Discount Price: $" + discountPrice + "<br>");
        out.println("<a href='index.jsp'>Back</a>");
        out.println("</body></html>");
    }
}
