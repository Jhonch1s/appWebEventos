<aside class="ev-sidebar dash-aside panel" aria-label="Menú de eventos">
  <div class="ev-sidebar__inner">
    <div class="ev-userbox dash-aside__head">
      <c:choose>
        <c:when test="${not empty sessionScope.student}">
          <p class="ev-userbox__greet dash-aside__greet">¡Hola,</p>
          <p class="ev-userbox__name dash-aside__sub">
              ${sessionScope.student.name}!
          </p>
        </c:when>
        <c:otherwise>
          <p class="ev-userbox__greet dash-aside__greet">¡Bienvenido!</p>
        </c:otherwise>
      </c:choose>
      <hr class="ev-userbox__divider" />
    </div>

    <!-- Navegación -->
    <nav class="dash-nav" aria-label="Navegación principal">
      <a class="ev-navlink dash-nav__link ${sideActive == 'create' ? 'is-active' : ''}"
         href="${pageContext.request.contextPath}/events/create"
         data-key="create"
         aria-current="${sideActive == 'create' ? 'page' : 'false'}">
        <svg class="ev-ic" height="20px" width="20px" viewBox="0 0 24 24" aria-hidden="true">
          <path d="M12 5v14M5 12h14" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <span>Crear evento</span>
      </a>

      <a class="ev-navlink dash-nav__link ${sideActive == 'list' ? 'is-active' : ''}"
         href="${pageContext.request.contextPath}/events"
         data-key="list"
         aria-current="${sideActive == 'list' ? 'page' : 'false'}">
        <svg class="ev-ic" height="20px" width="20px" viewBox="0 0 24 24" aria-hidden="true">
          <path d="M4 6h16M4 12h16M4 18h10" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <span>Listar eventos</span>
      </a>

      <a class="ev-navlink dash-nav__link ${sideActive == 'edit' ? 'is-active' : ''}"
         href="${pageContext.request.contextPath}/events/edit"
         aria-current="${sideActive == 'edit' ? 'page' : 'false'}">
        <svg class="ev-ic" height="20px" width="20px" viewBox="0 0 24 24" aria-hidden="true">
          <path d="M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04a1.003 1.003 0 0 0 0-1.42l-2.34-2.34a1.003 1.003 0 0 0-1.42 0l-1.83 1.83 3.75 3.75 1.84-1.82z"
                fill="currentColor"/>
        </svg>
        <span>Editar evento</span>
      </a>

      <a class="ev-navlink dash-nav__link ${sideActive == 'calendar' ? 'is-active' : ''}"
         href="${pageContext.request.contextPath}/calendar"
         data-key="calendar"
         aria-current="${sideActive == 'calendar' ? 'page' : 'false'}">
        <svg class="ev-ic" height="20px" width="20px" viewBox="0 0 24 24" aria-hidden="true">
          <path d="M7 3v4M17 3v4M4 9h16M5 21h14a1 1 0 0 0 1-1V7H4v13a1 1 0 0 0 1 1Z"
                fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <span>Calendario</span>
      </a>
    </nav>
  </div>
</aside>
