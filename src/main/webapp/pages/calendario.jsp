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
  <title>Calendario Eventos | Evaluacion</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
  <link href="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.18/index.global.min.css" rel="stylesheet">
  <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">

</head>
<body>
<div class="ev-layout">
  <jsp:include page="/pages/modulos/sidebar.jsp" />
  <main class="ev-content panel animate-float w-960 ev-scrollbox dash__main" style="height:600px;">
    <h2 class="title" style="margin-top:0;">Calendario de eventos</h2>
    <div id="calendar"></div>
  </main>

</div>
<script src="https://cdn.jsdelivr.net/npm/fullcalendar@6.1.18/index.global.min.js"></script>
<script>
  document.addEventListener('DOMContentLoaded', function () {
    const el = document.getElementById('calendar');

    const calendar = new FullCalendar.Calendar(el, {
      initialView: 'dayGridMonth',// vista mensual
      locale: 'es',
      height: '470',
      headerToolbar: {
        left: 'prev,next today',
        center: 'title',
        right: ''
      },

      // Carga eventos desde un feed JSON, servlet que hacemos
      events: {
        url: '<%=request.getContextPath()%>/api/events',
        method: 'GET',
        failure: function() {
          alert('No se pudieron cargar los eventos');
        }
      },

      // Muestra varios eventos por día
      dayMaxEvents: true,

      // (Opcional) al hacer click en evento
      eventClick: function(info) {
        // Abrí edición, o mostrás un modal
        window.location.href = '<%=request.getContextPath()%>/events/edit?id=' + info.event.id;
      },
    });

    calendar.render();
  });
</script>
</body>
</html>
