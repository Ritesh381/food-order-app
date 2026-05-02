<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Something went wrong</h1>
    <c:if test="${not empty errorMessage}">
        <div class="alert">${errorMessage}</div>
    </c:if>
    <div class="actions">
        <a class="btn" href="${pageContext.request.contextPath}/restaurants">Back to Restaurants</a>
    </div>
</div>
</body>
</html>
