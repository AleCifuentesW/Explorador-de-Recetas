<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Explorador de Recetas</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <h1>Explorador de Recetas</h1>
    <h2>Lista de recetas</h2>
    <ul>
        <c:forEach var="receta" items="${listaRecetas}">
            <li>
                <a href="${pageContext.request.contextPath}/recetas/${receta}">
                    ${receta}
                </a>
            </li>
        </c:forEach>
    </ul>
</body>
</html>
