<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Erro - EstudantilPro</title>
</head>
<body>
<h2>Ocorreu um erro</h2>
<p>Desculpe, algo deu errado. Tente novamente mais tarde.</p>

<%-- CORRIGIDO: Atualizado de javax para jakarta para funcionar no Tomcat 10 --%>
<c:if test="${not empty requestScope['jakarta.servlet.error.message']}">
    <p><strong>Detalhes:</strong> ${requestScope['jakarta.servlet.error.message']}</p>
</c:if>

<p><a href="${pageContext.request.contextPath}/">Voltar ao início</a></p>
</body>
</html>