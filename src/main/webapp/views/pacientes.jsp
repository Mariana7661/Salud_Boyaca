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
    <title><fmt:message key="nav.pacientes" /> - SaludBoyacá</title>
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
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
            <h1 style="color: var(--color-primario);"><fmt:message key="pacientes.title" /></h1>
            <div style="display: flex; gap: 0.5rem;">
                <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                    <a href="${pageContext.request.contextPath}/views/pacientes?accion=nuevo" class="btn-saludboyaca" style="background-color: var(--color-sena);">
                        <i class="fas fa-plus"></i> <fmt:message key="pacientes.nuevo" />
                    </a>
                </c:if>
            </div>
        </div>

        <div style="background: white; padding: 1.5rem; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05);">
            <table class="data-table">
                <thead>
                    <tr>
                        <th><fmt:message key="tabla.documento" /></th>
                        <th><fmt:message key="tabla.nombre" /></th>
                        <th><fmt:message key="tabla.eps" /></th>
                        <th><fmt:message key="tabla.vereda" /></th>
                        <th><fmt:message key="tabla.acciones" /></th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${listaPacientes}">
                        <tr>
                            <td>${p.documento}</td>
                            <td>${p.nombres} ${p.apellidos}</td>
                            <td>${p.eps}</td>
                            <td>${p.veredaBarrio}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                                        <a href="${pageContext.request.contextPath}/views/pacientes?accion=editar&id=${p.id}"><fmt:message key="accion.editar" /></a> |
                                        <a href="${pageContext.request.contextPath}/views/pacientes?accion=eliminar&id=${p.id}" 
                                           style="color:red" 
                                           onclick="return confirm('<fmt:message key="confirm.eliminar.paciente" />')">
                                           <fmt:message key="accion.eliminar" />
                                        </a>
                                    </c:when>
                                    <c:otherwise>
                                        <span style="color: #95A5A6;"><i class="fas fa-lock"></i> Solo lectura</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
