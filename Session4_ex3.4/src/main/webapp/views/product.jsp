<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Danh sách sản phẩm</h2>
<div>Tìm kiếm sản phẩm</div>
<form action="" method="get">
    <input type="text" name="name">
    <input type="submit" value="Tìm kiếm" />
</form>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên sản phẩm</th>
        <th>Giá</th>
        <th>Số lượng</th>
        <th>Mô tả</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${products}" var="products">
    <tr>
        <td>${products.id}</td>
        <td>${products.productName}</td>
        <td>${products.price}</td>
        <td>${products.stock}</td>
        <td>${products.description}</td>
    </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
