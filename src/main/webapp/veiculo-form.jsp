<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Veículo - Form</title>
</head>
<body>
<c:if test="${not empty erro}">
    <div style="color:red">${erro}</div>
</c:if>
<c:choose>
    <c:when test="${not empty veiculo}">
        <h2>Editar Veículo</h2>
    </c:when>
    <c:otherwise>
        <h2>Novo Veículo</h2>
    </c:otherwise>
</c:choose>
<form action="${pageContext.request.contextPath}/veiculos" method="post">
    <input type="hidden" name="action" value="${empty veiculo ? 'insert' : 'update'}" />
    <c:if test="${not empty veiculo}">
        <input type="hidden" name="id" value="${veiculo.id}" />
    </c:if>
    <label>Modelo: <input type="text" name="modelo" value="${veiculo.modelo}" required/></label><br/>
    <label>Placa: <input type="text" name="placa" value="${veiculo.placa}" required/></label><br/>
    <button type="submit">Salvar</button>
</form>
<a href="${pageContext.request.contextPath}/veiculos?action=list">Voltar</a>
</body>
</html>
