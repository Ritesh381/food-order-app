<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Restaurant</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Edit Restaurant</h1>
    <c:if test="${not empty errorMessage}">
        <div class="alert">${errorMessage}</div>
    </c:if>
    <form:form action="${pageContext.request.contextPath}/restaurants/update" method="post" modelAttribute="restaurant">
        <form:hidden path="id" />
        <div class="form-row">
            <label for="name">Name</label>
            <form:input path="name" id="name" />
            <form:errors path="name" cssClass="error" />
        </div>
        <div class="form-row">
            <label for="location">Location</label>
            <form:input path="location" id="location" />
            <form:errors path="location" cssClass="error" />
        </div>
        <div class="form-row">
            <label for="rating">Rating (0-5)</label>
            <form:input path="rating" id="rating" />
            <form:errors path="rating" cssClass="error" />
        </div>
        <div class="actions">
            <button type="submit" class="btn primary">Update</button>
            <a class="btn" href="${pageContext.request.contextPath}/restaurants">Back</a>
        </div>
    </form:form>
</div>
</body>
</html>
