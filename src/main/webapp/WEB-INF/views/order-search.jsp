<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Lookup</title>
    <meta charset="UTF-8"/>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 2rem;
        }
        form {
            max-width: 420px;
        }
        label {
            display: block;
            margin-top: 1rem;
            font-weight: bold;
        }
        input[type="text"] {
            width: 100%;
            padding: 0.6rem;
            box-sizing: border-box;
        }
        button {
            margin-top: 1.5rem;
            padding: 0.6rem 1.2rem;
            cursor: pointer;
        }
    </style>
</head>
<body>
<h2>Search Order</h2>
<form action="/orders/search" method="get">
    <label for="orderId">Order ID</label>
    <input id="orderId" name="orderId" type="text" placeholder="Enter order ID"/>

    <label for="customerNumber">Customer Number</label>
    <input id="customerNumber" name="customerNumber" type="text" placeholder="Enter customer number"/>

    <button type="submit">Search</button>
</form>
</body>
</html>
