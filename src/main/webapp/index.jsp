<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Product Discount Calculator</title>
</head>
<body>
<h3>Product Discount Calculator</h3>
<form action="display-discount" method="post">
    Product Description: <input type="text" name="description"><br><br>
    List Price: <input type="text" name="price"><br><br>
    Discount Percent: <input type="text" name="discountPercent"><br><br>
    <input type="submit" value="Calculate Discount">
</form>
</body>
</html>
