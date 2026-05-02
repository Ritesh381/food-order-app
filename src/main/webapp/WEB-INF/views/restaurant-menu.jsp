<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Restaurant Menu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Restaurant Menu (Join)</h1>
    <div class="actions">
        <a class="btn" href="${pageContext.request.contextPath}/restaurants">Restaurants</a>
    </div>
    <table>
        <thead>
        <tr>
            <th>Restaurant</th>
            <th>Menu Item</th>
            <th>Price</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${menuDetails}" var="detail">
            <tr>
                <td>${detail.restaurantName}</td>
                <td>${detail.itemName}</td>
                <td>${detail.price}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
