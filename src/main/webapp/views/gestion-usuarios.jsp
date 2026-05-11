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
    <title>Gestión de Usuarios - SaludBoyacá</title>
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
                    <a href="${pageContext.request.contextPath}/views/usuarios" style="color: white; text-decoration: none; font-weight: 500; border-bottom: 2px solid white;">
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
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
            <h1 style="color: var(--color-primario);"><fmt:message key="gestion.usuarios.title" /></h1>
            <a href="${pageContext.request.contextPath}/views/usuarios?accion=nuevo" class="btn-saludboyaca" style="background-color: var(--color-sena);">
                <i class="fas fa-plus"></i> <fmt:message key="gestion.usuarios.nuevo" />
            </a>
        </div>

        <div style="background: white; padding: 1.5rem; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05);">
            <table class="data-table">
                <thead>
                    <tr>
                        <th><fmt:message key="tabla.nombre" /></th>
                        <th><fmt:message key="tabla.documento" /></th>
                        <th><fmt:message key="tabla.email" /></th>
                        <th><fmt:message key="tabla.rol" /></th>
                        <th><fmt:message key="tabla.especialidad" /></th>
                        <th><fmt:message key="tabla.usuario" /></th>
                        <th><fmt:message key="tabla.acciones" /></th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="u" items="${listaUsuarios}">
                        <tr>
                            <td>${u.nombres} ${u.apellidos}</td>
                            <td>${u.documento}</td>
                            <td>${u.email}</td>
                            <td>
                                <span class="badge-rol-${u.rol.toLowerCase()}" style="padding: 4px 8px; border-radius: 4px; font-size: 0.85em; font-weight: bold; background: #eee;">
                                    ${u.rol}
                                </span>
                            </td>
                            <td>${not empty u.especialidad ? u.especialidad : '-'}</td>
                            <td><code>${u.username}</code></td>
                            <td>
                                <c:if test="${u.id != usuarioLogueado.id}">
                                    <a href="${pageContext.request.contextPath}/views/usuarios?accion=eliminar&id=${u.id}" style="color:red" onclick="return confirm('¿Seguro que desea desactivar este usuario?')">
                                        <i class="fas fa-user-slash"></i>
                                    </a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
