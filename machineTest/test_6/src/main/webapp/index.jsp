<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Product Form</h2>
    <form method="post">
        ID: <input type="text" name="id"> <br><br>
        NAME: <input type="text" name="name"> <br><br>
        CATEGORY: <input type="text" name="category"> <br><br>
        PRICE: <input type="text" name="price"> <br><br>
        QUANTITY: <input type="text" name="quantity"> <br><br>

        <input type="submit" name="action" value="Insert">
        <input type="submit" name="action" value="Update">
        <input type="submit" name="action" value="ViewAll">
        <input type="submit" name="action" value="Delete">
    </form>
    <hr>
</body>
</html>