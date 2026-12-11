
package com.foodOrdering;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String customerName =
                request.getParameter("customerName");

        String mobileNumber =
                request.getParameter("mobileNumber");

        String[] selectedFoods =
                request.getParameterValues("foodItems");

        String orderType =
                request.getParameter("orderType");

        int quantity;

        try {
            quantity = Integer.parseInt(
                    request.getParameter("quantity"));
        } catch (NumberFormatException e) {
            response.sendError(400, "Invalid quantity");
            return;
        }

        if (selectedFoods == null || selectedFoods.length == 0 ||
                quantity < 1 || quantity > 20 ||
                customerName == null || customerName.trim().isEmpty() ||
                mobileNumber == null ||
                !mobileNumber.matches("[0-9]{10}") ||
                !("Dine-in".equals(orderType) ||
                  "Takeaway".equals(orderType))) {

            response.sendError(400, "Invalid order details");
            return;
        }

        List<String> foodList = new ArrayList<String>();

        double totalAmount = 0;

        for (String food : selectedFoods) {

            double price = 0;

            if ("Pizza".equals(food)) {
                price = 200;
            } else if ("Burger".equals(food)) {
                price = 100;

            }
         else if ("Chicken".equals(food)) {
            price = 150;

        }else if ("Biryani".equals(food)) {
                price = 180;
            } else {
                response.sendError(400, "Invalid food item");
                return;
            }

            foodList.add(food);
            totalAmount += price * quantity;
        }

        Order order = new Order(
                customerName,
                mobileNumber,
                foodList,
                quantity,
                orderType,
                totalAmount
        );

        ArrayList<Order> orders =
                (ArrayList<Order>) getServletContext()
                .getAttribute("orders");

        if (orders == null) {

            orders = new ArrayList<Order>();

            getServletContext().setAttribute("orders", orders);
        }

        synchronized (orders) {
            orders.add(order);
        }

        request.setAttribute("order", order);

        request.getRequestDispatcher("orderConfirmation.jsp")
               .forward(request, response);
    }
}
