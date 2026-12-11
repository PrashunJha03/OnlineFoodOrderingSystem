
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.foodOrdering.Order" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Orders</title>
</head>
<body>

    <h2>All Food Orders</h2>

    <%
        ArrayList<Order> orders =
            (ArrayList<Order>) application.getAttribute("orders");
    %>

    <table border="1" cellpadding="10">

        <tr>
            <th>Customer Name</th>
            <th>Mobile Number</th>
            <th>Food Items</th>
            <th>Quantity</th>
            <th>Order Type</th>
            <th>Total Amount</th>
        </tr>

        <%
            if (orders != null) {
                synchronized (orders) {
                    for (Order o : orders) {
        %>

        <tr>
            <td><%= o.getCustomerName() %></td>

            <td><%= o.getMobileNumber() %></td>

            <td><%= String.join(", ", o.getFoodItems()) %></td>

            <td><%= o.getQuantity() %></td>

            <td><%= o.getOrderType() %></td>

            <td>Rs. <%= o.getTotalAmount() %></td>
        </tr>

        <%
                    }
                }
            }
        %>

    </table>

    <br>

    <a href="order.html">Back to Order Page</a>

</body>
</html>
