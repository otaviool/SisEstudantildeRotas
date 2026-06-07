<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Veículos</title>
</head>
<body>
<c:if test="${not empty sessionScope.flash}">
    <div style="color:green">${sessionScope.flash}</div>
    <c:remove var="flash" scope="session"/>
</c:if>
<h2>Veículos</h2>
<a href="${pageContext.request.contextPath}/veiculos?action=new">Novo Veículo</a> |
<a href="${pageContext.request.contextPath}/logout">Sair</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Modelo</th>
        <th>Placa</th>
        <th>Ações</th>
    </tr>
    <c:forEach var="v" items="${veiculos}">
        <tr>
            <td>${v.id}</td>
            <td>${v.modelo}</td>
            <td>${v.placa}</td>
            <td>
                <a href="${pageContext.request.contextPath}/veiculos?action=edit&id=${v.id}">Editar</a>
                <a href="${pageContext.request.contextPath}/veiculos?action=delete&id=${v.id}" onclick="return confirm('Confirma?');">Excluir</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
