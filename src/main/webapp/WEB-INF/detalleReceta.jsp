<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Detalle de Receta</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <h1>Detalle de Receta</h1>
    <c:if test="${not empty Auch}">
        <p class="error">${Auch}</p>
        <p><a href="${pageContext.request.contextPath}/recetas">Volver a la lista</a></p>
    </c:if>

    <c:if test="${empty Auch}">
        <h2>${nombreReceta}</h2>
        <h3>Ingredientes</h3>
        <ul>
            <c:forEach var="ing" items="${ingredientes}">
                <li>${ing}</li>
            </c:forEach>
        </ul>

        <p><a href="${pageContext.request.contextPath}/recetas">Volver a la lista</a></p>
    </c:if>
</body>
</html>
