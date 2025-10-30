<%--
  Created by IntelliJ IDEA.
  User: jhonc
  Date: 29/10/2025
  Time: 21:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>

<html>
<head>
    <title>Listar de Eventos | Evaluacion</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/sidebar.css">
    <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/img/favicon.png">

</head>
<body>
<div class="ev-layout">
    <jsp:include page="/pages/modulos/sidebar.jsp" />
    <main class="ev-content panel animate-float ev-scrollbox" style="width:1000px;height:600px;">
        <h2 class="title" style="margin-top:0;">Mis eventos</h2>
        <p class="text-muted">Listado de eventos creados</p>

        <c:if test="${param.ok == '1'}">
            <p class="alert alert--ok">Evento eliminado.</p>
        </c:if>
        <c:if test="${not empty param.err}">
            <p class="alert alert--err">${param.err}</p>
        </c:if>

        <c:choose>
            <c:when test="${empty events}">
                <p>No hay eventos registrados aún.</p>
                <p><a class="link" href="${pageContext.request.contextPath}/events/new">Crear tu primer evento</a></p>
            </c:when>

            <c:otherwise>
                <table class="table ev-table">
                    <thead>
                    <tr>
                        <th>Título</th>
                        <th>Fecha</th>
                        <th>Tipo</th>
                        <th>Descripción</th>
                        <th>Acciones</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="ev" items="${events}">
                        <tr>
                            <td>${ev.title}</td>
                            <td>${ev.eventDate}</td>
                            <td>${ev.eventType}</td>
                            <td>${ev.description}</td>
                            <td>
                                <a class="link" href="${pageContext.request.contextPath}/events/edit?id=${ev.id}">Editar</a> |
                                <a class="link" href="${pageContext.request.contextPath}/events/delete?id=${ev.id}"
                                   onclick="return confirm('¿Eliminar este evento?');">Eliminar</a>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </main>


</div>
</body>
</html>
