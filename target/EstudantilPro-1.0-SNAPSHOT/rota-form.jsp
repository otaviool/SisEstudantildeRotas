<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Rota - Form</title>
<%@ include file="header.jsp" %>
</head>
<body>
<c:if test="${not empty sessionScope.flash}">
    <div style="color:green">${sessionScope.flash}</div>
    <c:remove var="flash" scope="session"/>
</c:if>
<c:if test="${not empty erro}">
    <div style="color:red">${erro}</div>
</c:if>
<c:choose>
    <c:when test="${not empty rota}">
        <h2>Editar Rota</h2>
    </c:when>
    <c:otherwise>
        <h2>Nova Rota</h2>
    </c:otherwise>
</c:choose>
<form action="${pageContext.request.contextPath}/rotas" method="post">
    <input type="hidden" name="action" value="${empty rota ? 'insert' : 'update'}" />
    <c:if test="${not empty rota}">
        <input type="hidden" name="id" value="${rota.id}" />
    </c:if>
    <label>Nome: <input type="text" name="nome" value="${rota.nome}" required/></label><br/>
    <label>Horário (HH:mm): <input type="time" name="horarioPartida" value="${rota.horarioPartida}"/></label><br/>
    <label>Capacidade: <input type="number" name="capacidadeMaxima" value="${rota.capacidadeMaxima}" min="0"/></label><br/>
    <label>Ativa: <input type="checkbox" name="ativa" <c:if test="${rota.ativa}">checked</c:if>/></label><br/>
    <label>Veículo:
        <select name="idVeiculo">
            <option value="">-- selecione --</option>
            <c:forEach var="v" items="${veiculos}">
                <option value="${v.id}" <c:if test="${not empty rota and rota.idVeiculo == v.id}">selected</c:if>>${v.modelo} - ${v.placa}</option>
            </c:forEach>
        </select>
    </label><br/>
    <button type="submit">Salvar</button>
</form>
<a href="${pageContext.request.contextPath}/rotas?action=list">Voltar</a>
</body>
</html>
