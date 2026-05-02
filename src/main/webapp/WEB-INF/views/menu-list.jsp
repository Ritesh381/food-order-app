<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Menu Items</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Menu Items</h1>
    <div class="actions">
        <a class="btn primary" href="${pageContext.request.contextPath}/menu-items/new">Add Menu Item</a>
        <a class="btn" href="${pageContext.request.contextPath}/restaurants">Restaurants</a>
    </div>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Item Name</th>
            <th>Category</th>
            <th>Price</th>
            <th>Restaurant</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${menuItems}" var="menuItem">
            <tr>
                <td>${menuItem.id}</td>
                <td>${menuItem.itemName}</td>
                <td>${menuItem.category}</td>
                <td>${menuItem.price}</td>
                <td>${menuItem.restaurant.name}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
