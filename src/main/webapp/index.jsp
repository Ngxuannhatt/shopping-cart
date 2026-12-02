<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>

    <!-- Giữ lại lời chào khi người dùng đã đăng ký (Exercise 9-1) -->
    <c:if test="${cookie.firstNameCookie.value != null}">
        <p>Welcome back, <c:out value="${cookie.firstNameCookie.value}"/></p>
    </c:if>

    <h1>CD list</h1>

    <table>
        <tr>
            <th>Description</th>
            <th class="right">Price</th>
            <th>&nbsp;</th>
            <th>Download</th>
        </tr>
        <c:forEach var="product" items="${products}">
            <tr>
                <td><c:out value="${product.description}"/></td>
                <td class="right">${product.priceCurrencyFormat}</td>
                <td>
                    <form action="cart" method="post">
                        <input type="hidden" name="productCode" value="<c:out value='${product.code}'/>">
                        <input type="submit" value="Add to cart">
                    </form>
                </td>
                <td>
                    <a href="download?action=checkUser&amp;productCode=<c:out value='${product.code}'/>">
                        Download
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>