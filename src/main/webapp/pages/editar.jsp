<%--
  Created by IntelliJ IDEA.
  User: jhonc
  Date: 29/10/2025
  Time: 21:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <title>Editar Evento | Evaluacion</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
  <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">

</head>
<body>
<div class="ev-layout">
  <jsp:include page="/pages/modulos/sidebar.jsp" />
  <main class="ev-content panel animate-float w-960 dash__main">
    <h2 class="title" style="margin-top:0;">Editar evento</h2>

    <c:if test="${not empty errorMsg}">
      <p class="alert alert--err"><c:out value="${errorMsg}"/></p>
    </c:if>

    <form class="form form-l" action="${pageContext.request.contextPath}/events/update" method="post">
      <input type="hidden" name="id" value="${form_id}" />

      <label class="label" for="title">Título</label><br>
      <input class="input" type="text" id="title" name="title" value="${form_title}" required><br><br>

      <label class="label" for="description">Descripción</label><br>
      <textarea class="input" id="description" name="description" rows="4" cols="40">${form_description}</textarea><br><br>

      <label class="label" for="event_date">Fecha del evento</label><br>
      <input class="input" type="date" id="event_date" name="event_date"
             value="${form_event_date}" required><br><br>

      <label class="label" for="event_type">Tipo de evento</label><br>
      <select class="input" id="event_type" name="event_type" required>
        <option value="">Seleccionar...</option>
        <option value="reunión"      ${form_event_type == 'reunión' ? 'selected' : ''}>Reunión</option>
        <option value="entrega"      ${form_event_type == 'entrega' ? 'selected' : ''}>Entrega</option>
        <option value="presentación" ${form_event_type == 'presentación' ? 'selected' : ''}>Presentación</option>
        <option value="otro"         ${form_event_type == 'otro' ? 'selected' : ''}>Otro</option>
      </select><br><br>

      <button class="btn" type="submit">Guardar cambios</button>
      <a class="link" href="${pageContext.request.contextPath}/events">Cancelar</a>
    </form>
  </main>

</div>
</body>
</html>
