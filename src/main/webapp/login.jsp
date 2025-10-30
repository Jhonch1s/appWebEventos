<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Portal de Eventos | Login</title>
    <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body class="page page--auth">

<form class="login-box" action="${pageContext.request.contextPath}/login" method="post">
    <h1 class="title">Iniciar sesión</h1>

    <c:if test="${not empty errorMsg}">
        <div class="error">${errorMsg}</div>
    </c:if>

    <label class="label" for="email">Correo electrónico</label>
    <input class="input" type="email" id="email" name="email" required />

    <div class="spacer" style="height:12px;"></div>

    <label class="label" for="password">Contraseña</label>
    <input class="input" type="password" id="password" name="password" required />

    <div class="spacer" style="height:16px;"></div>

    <button class="btn" type="submit">Entrar</button>
</form>

<p>
    <a class="link" href="${pageContext.request.contextPath}/registro">Registrate</a>
</p>

<script src="${pageContext.request.contextPath}/assets/js/login.js"></script>
</body>
</html>
