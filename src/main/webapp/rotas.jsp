<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Rotas</title>
</head>
<body>
<c:if test="${not empty sessionScope.flash}">
    <div style="color:green">${sessionScope.flash}</div>
    <c:remove var="flash" scope="session"/>
</c:if>
<h2>Rotas</h2>
<a href="${pageContext.request.contextPath}/rotas?action=new">Nova Rota</a>
|
<a href="${pageContext.request.contextPath}/logout">Sair</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Horário</th>
        <th>Capacidade</th>
        <th>Ativa</th>
        <th>Veículo</th>
        <th>Ações</th>
    </tr>
    <c:forEach var="r" items="${rotas}">
        <tr>
            <td>${r.id}</td>
            <td>${r.nome}</td>
            <td>${r.horarioPartida}</td>
            <td>${r.capacidadeMaxima}</td>
            <td><c:out value="${r.ativa}"/></td>
            <td>${r.nomeVeiculo}</td>
            <td>
                <a href="${pageContext.request.contextPath}/rotas?action=edit&id=${r.id}">Editar</a>
                <a href="${pageContext.request.contextPath}/rotas?action=delete&id=${r.id}" onclick="return confirm('Confirma?');">Excluir</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
