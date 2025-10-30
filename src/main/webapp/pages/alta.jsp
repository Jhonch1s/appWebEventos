<%--
  Created by IntelliJ IDEA.
  User: jhonc
  Date: 29/10/2025
  Time: 21:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Alta de Evento | Evaluacion</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
  <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">

</head>
<body>
<div class="ev-layout">
<jsp:include page="/pages/modulos/sidebar.jsp" />
  <main class="ev-content dash__main panel animate-float w-960">
    <h2 class="title" style="margin-top:0;">Crear nuevo evento</h2>

    <form action="${pageContext.request.contextPath}/events/create" method="post">
      <label class="label" for="title">Título</label><br>
      <input class="input" type="text" id="title" name="title" required><br><br>

      <label class="label" for="description">Descripción</label><br>
      <textarea class="input" id="description" name="description" rows="4" cols="40"></textarea><br><br>

      <label class="label" for="event_date">Fecha del evento</label><br>
      <input class="input" type="date" id="event_date" name="event_date" required><br><br>

      <label class="label" for="event_type">Tipo de evento</label><br>
      <select class="input" id="event_type" name="event_type" required>
        <option value="">Seleccionar...</option>
        <option value="reunión">Reunión</option>
        <option value="entrega">Entrega</option>
        <option value="presentación">Presentación</option>
        <option value="otro">Otro</option>
      </select><br><br>

      <button class="btn" type="submit">Guardar evento</button>
    </form>
  </main>

</div>
</body>
</html>
