<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - EstudantilPro</title>
</head>
<body>
<h2>Login</h2>
<c:if test="${not empty erro}">
    <div style="color:red">${erro}</div>
</c:if>
<form action="${pageContext.request.contextPath}/login" method="post">
    <label>Email: <input type="email" name="email" required></label><br/>
    <label>Senha: <input type="password" name="senha" required></label><br/>
    <button type="submit">Entrar</button>
</form>
</body>
</html>
