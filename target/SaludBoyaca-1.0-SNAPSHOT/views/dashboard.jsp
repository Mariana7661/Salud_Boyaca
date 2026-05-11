<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'es'}" />
<fmt:setBundle basename="messages" />

<!DOCTYPE html>
<html lang="${sessionScope.lang != null ? sessionScope.lang : 'es'}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - SaludBoyacá</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <nav class="navbar-saludboyaca">
        <div style="display: flex; align-items: center; gap: 1rem;">
            <div style="font-size: 1.5rem; font-weight: 700;">
                <i class="fas fa-heartbeat"></i> SaludBoyacá
            </div>
            <div style="display: flex; gap: 1rem; margin-left: 2rem;">
                <a href="${pageContext.request.contextPath}/views/dashboard" style="color: white; text-decoration: none; font-weight: 500;">
                    <fmt:message key="nav.dashboard" />
                </a>
                <a href="${pageContext.request.contextPath}/views/pacientes" style="color: white; text-decoration: none; font-weight: 500;">
                    <fmt:message key="nav.pacientes" />
                </a>
                <a href="${pageContext.request.contextPath}/views/citas" style="color: white; text-decoration: none; font-weight: 500;">
                    <fmt:message key="nav.citas" />
                </a>
                <a href="${pageContext.request.contextPath}/views/horarios" style="color: white; text-decoration: none; font-weight: 500;">
                    <fmt:message key="nav.horarios" />
                </a>
                <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                    <a href="${pageContext.request.contextPath}/views/usuarios" style="color: white; text-decoration: none; font-weight: 500;">
                        <fmt:message key="nav.personal" />
                    </a>
                </c:if>
            </div>
        </div>
        <div style="display: flex; align-items: center; gap: 1rem;">
            <div class="language-selector" style="margin-bottom: 0;">
                <a href="${pageContext.request.contextPath}/language?lang=es" style="color: white;">🇨🇴 ES</a>
                <a href="${pageContext.request.contextPath}/language?lang=en" style="color: white;">🇺🇸 EN</a>
                <a href="${pageContext.request.contextPath}/language?lang=it" style="color: white;">🇮🇹 IT</a>
            </div>
            <div style="display: flex; align-items: center; gap: 0.5rem;">
                <i class="fas fa-user"></i>
                <span>${usuarioLogueado.nombres}</span>
            </div>
            <a href="${pageContext.request.contextPath}/logout" style="color: white; text-decoration: none;">
                <i class="fas fa-sign-out-alt"></i>
            </a>
        </div>
    </nav>

    <div class="dashboard-container">
        <div class="stats-grid">
            <div class="card-stat citas-hoy">
                <div class="stat-icon" style="color: var(--color-primario);">
                    <i class="fas fa-calendar-day"></i>
                </div>
                <div class="stat-number">${citasHoy}</div>
                <div class="stat-label"><fmt:message key="stats.citas.hoy" /></div>
            </div>
            <div class="card-stat pendientes">
                <div class="stat-icon" style="color: var(--color-amber);">
                    <i class="fas fa-clock"></i>
                </div>
                <div class="stat-number">${citasPendientes}</div>
                <div class="stat-label"><fmt:message key="stats.pendientes" /></div>
            </div>
            <div class="card-stat mes">
                <div class="stat-icon" style="color: var(--color-sena);">
                    <i class="fas fa-calendar-alt"></i>
                </div>
                <div class="stat-number">${citasMes}</div>
                <div class="stat-label"><fmt:message key="stats.mes" /></div>
            </div>
            <div class="card-stat pacientes">
                <div class="stat-icon" style="color: var(--color-celeste);">
                    <i class="fas fa-users"></i>
                </div>
                <div class="stat-number">${totalPacientes}</div>
                <div class="stat-label"><fmt:message key="stats.pacientes" /></div>
            </div>
        </div>

        <div style="margin-top: 2rem;">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1rem;">
                <h2 style="color: var(--color-primario);"><fmt:message key="proximas.citas" /></h2>
                <div style="display: flex; gap: 0.5rem;">
                    <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                        <a href="${pageContext.request.contextPath}/views/citas?accion=nuevo" class="btn-saludboyaca">
                            <i class="fas fa-plus"></i> <fmt:message key="nueva.cita" />
                        </a>
                        <a href="${pageContext.request.contextPath}/views/pacientes?action=nuevo" class="btn-saludboyaca" style="background-color: var(--color-sena);">
                            <i class="fas fa-user-plus"></i> <fmt:message key="nuevo.paciente" />
                        </a>
                        <a href="${pageContext.request.contextPath}/views/usuarios?accion=nuevo" class="btn-saludboyaca" style="background-color: #f39c12;">
                            <i class="fas fa-users-cog"></i> Nuevo Personal
                        </a>
                    </c:if>
                    <c:if test="${usuarioLogueado.rol == 'MEDICO'}">
                        <a href="${pageContext.request.contextPath}/views/citas?accion=exportar-dia" class="btn-saludboyaca" style="background-color: var(--color-celeste);">
                            <i class="fas fa-file-pdf"></i> <fmt:message key="accion.imprimir" /> Citas Hoy
                        </a>
                    </c:if>
                </div>
            </div>
            
            <table class="data-table">
                <thead>
                    <tr>
                        <th><fmt:message key="cita.hora" /></th>
                        <th><fmt:message key="cita.paciente" /></th>
                        <th><fmt:message key="cita.especialidad" /></th>
                        <th><fmt:message key="cita.estado" /></th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cita" items="${proximasCitas}">
                        <tr>
                            <td>${cita.horaCita}</td>
                            <td>${cita.nombrePaciente}</td>
                            <td>${cita.nombreEspecialidad}</td>
                            <td><span class="badge-estado-${cita.estado.toLowerCase()}">${cita.estado}</span></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
