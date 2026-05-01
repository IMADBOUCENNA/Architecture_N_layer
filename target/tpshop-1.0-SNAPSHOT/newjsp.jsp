<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Résultat Produit</title>
</head>
<body>

<h1>My Order</h1>

<c:choose>
    <c:when test="${not empty requestScope.error}">
        <p style="color:red;">${requestScope.error}</p>
    </c:when>
    <c:otherwise>
        <p>Produit : ${requestScope.product}</p>
        <p>Prix : ${requestScope.price}</p>
    </c:otherwise>
</c:choose>

<h1>Cart</h1>
<ul>
    <c:forEach var="p" items="${requestScope.products}">
        <li>${p}</li>
    </c:forEach>
</ul>

<p>Total Ordered : ${requestScope.total}</p>

<p><a href="index.html">Retour</a></p>

</body>
</html>