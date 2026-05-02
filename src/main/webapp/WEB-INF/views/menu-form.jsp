<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Menu Item</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Add Menu Item</h1>
    <c:if test="${not empty errorMessage}">
        <div class="alert">${errorMessage}</div>
    </c:if>
    <form:form action="${pageContext.request.contextPath}/menu-items/save" method="post" modelAttribute="menuItem">
        <div class="form-row">
            <label for="itemName">Item Name</label>
            <form:input path="itemName" id="itemName" />
            <form:errors path="itemName" cssClass="error" />
        </div>
        <div class="form-row">
            <label for="price">Price</label>
            <form:input path="price" id="price" />
            <form:errors path="price" cssClass="error" />
        </div>
        <div class="form-row">
            <label for="category">Category</label>
            <form:input path="category" id="category" />
            <form:errors path="category" cssClass="error" />
        </div>
        <div class="form-row">
            <label for="restaurantId">Restaurant</label>
            <select id="restaurantId" name="restaurantId" required>
                <option value="">Select a restaurant</option>
                <c:forEach items="${restaurants}" var="restaurant">
                    <option value="${restaurant.id}">${restaurant.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="actions">
            <button type="submit" class="btn primary">Save</button>
            <a class="btn" href="${pageContext.request.contextPath}/menu-items">Back</a>
        </div>
    </form:form>
</div>
</body>
</html>
