<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Restaurants</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Restaurants</h1>
    <div class="actions">
        <a class="btn primary" href="${pageContext.request.contextPath}/restaurants/new">Add Restaurant</a>
        <a class="btn" href="${pageContext.request.contextPath}/menu-items/new">Add Menu Item</a>
        <a class="btn" href="${pageContext.request.contextPath}/restaurants/menu">Restaurant Menu</a>
        <a class="btn" href="${pageContext.request.contextPath}/menu-items">Menu Items</a>
    </div>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Location</th>
            <th>Rating</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${restaurants}" var="restaurant">
            <tr>
                <td>${restaurant.id}</td>
                <td>${restaurant.name}</td>
                <td>${restaurant.location}</td>
                <td>${restaurant.rating}</td>
                <td>
                    <a class="btn" href="${pageContext.request.contextPath}/restaurants/edit/${restaurant.id}">Edit</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
