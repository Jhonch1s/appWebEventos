<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Registro | Evaluacion</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body class="page page--auth">

<div class="auth-wrap">
  <h1 class="title">Crear cuenta</h1>

  <% String error = (String) request.getAttribute("errorMsg"); %>
  <% if (error != null) { %>
  <p class="error"><%= error %></p>
  <% } %>

  <form class="form panel" action="<%= request.getContextPath() %>/registro" method="post">
    <label class="label" for="name">Nombre</label><br>
    <input class="input" type="text" id="name" name="name" required><br><br>

    <label class="label" for="email">Correo</label><br>
    <input class="input" type="email" id="email" name="email" required><br><br>

    <label class="label" for="password">Contraseña</label><br>
    <input class="input" type="password" id="password" name="password" required><br><br>

    <label class="label" for="password2">Confirmar contraseña</label><br>
    <input class="input" type="password" id="password2" name="password2" required><br><br>

    <button class="btn" type="submit">Registrarme</button>
  </form>

  <p>
    <a class="link" href="<%= request.getContextPath() %>/login">Ya tengo cuenta</a>
  </p>
</div>

<script src="${pageContext.request.contextPath}/assets/js/registro.js"></script>
</body>
</html>
