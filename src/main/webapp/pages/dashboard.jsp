<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Dashboard</title>
  <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="ev-layout">
      <jsp:include page="/pages/modulos/sidebar.jsp" />

  <main class="panel dash__main animate-float w-960">
    <div class="block-head">
      <h1 class="block-title">Panel principal</h1>
      <a class="btn" href="${pageContext.request.contextPath}/events/new">Nuevo evento</a>
    </div>

    <p class="text-muted">¡Gestiona con nosotros los evnetos próximos en tu vida!</p>

    <section class="section">
      <h3 class="title" style="margin:0 0 10px;">¿Eventos recientes y no sabes cómo organizarte?</h3>
      <div class="text-muted">Acá podés cargar tu lista de actividades próximas a recordar y podrás visualizar todo en formato calendario, ya sean cosas escolares como personales
        <br><br>
        <br><br> ¡Toma el caos por las riendas y avanza ordenadamente!
        <br><br> Consejo: Ancla esta web y deja de marearte en compromisos. 🦦
      </div>
    </section>
  </main>
</div>

</body>
</html>
