
<%@ page import="com.foodOrdering.Order" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Confirmation</title>
</head>
<body>

    <h2>Order Placed Successfully!</h2>

    <%
        Order o = (Order) request.getAttribute("order");
    %>

    <h3>Customer Details</h3>

    Customer Name: <%= o.getCustomerName() %>
    <br><br>

    Mobile Number: <%= o.getMobileNumber() %>
    <br><br>

    <h3>Order Details</h3>

    Food Items:
    <%= String.join(", ", o.getFoodItems()) %>
    <br><br>

    Quantity per Item: <%= o.getQuantity() %>
    <br><br>

    Order Type: <%= o.getOrderType() %>
    <br><br>

    <h3>
        Total Amount: Rs. <%= o.getTotalAmount() %>
    </h3>

    <a href="order.html">Place Another Order</a>
    <br><br>

    <a href="viewOrders.jsp">View All Orders</a>

</body>
</html>
