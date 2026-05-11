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
    <title><fmt:message key="citas.title" /> - SaludBoyacá</title>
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
            <h1 style="color: var(--color-primario);"><fmt:message key="citas.title" /></h1>
            <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                <a href="${pageContext.request.contextPath}/views/citas?accion=nuevo" class="btn-saludboyaca">
                    <i class="fas fa-plus"></i> <fmt:message key="nueva.cita" />
                </a>
            </c:if>
        </div>

        <div style="background: white; padding: 1.5rem; border-radius: 8px; margin-bottom: 1.5rem; box-shadow: 0 2px 5px rgba(0,0,0,0.05);">
            <form action="${pageContext.request.contextPath}/views/citas" method="GET" style="display: flex; gap: 1rem; align-items: flex-end; flex-wrap: wrap;">
                <div class="form-group" style="margin-bottom: 0;">
                    <label><fmt:message key="cita.estado" /></label>
                    <select name="estado" style="width: 200px; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                        <option value="">Todos</option>
                        <option value="PROGRAMADA">Programada</option>
                        <option value="CONFIRMADA">Confirmada</option>
                        <option value="ATENDIDA">Atendida</option>
                        <option value="CANCELADA">Cancelada</option>
                    </select>
                </div>
                <button type="submit" class="btn-saludboyaca">
                    <i class="fas fa-filter"></i> <fmt:message key="filtrar" />
                </button>
                <a href="${pageContext.request.contextPath}/views/citas" style="background: #95A5A6; color: white; text-decoration: none; padding: 0.75rem 1.5rem; border-radius: 8px; font-weight: 600;">
                    <fmt:message key="limpiar.filtros" />
                </a>
            </form>
        </div>

        <table class="data-table">
            <thead>
                <tr>
                    <th><fmt:message key="cita.fecha" /></th>
                    <th><fmt:message key="cita.hora" /></th>
                    <th><fmt:message key="cita.paciente" /></th>
                    <th><fmt:message key="cita.medico" /></th>
                    <th><fmt:message key="cita.especialidad" /></th>
                    <th><fmt:message key="cita.estado" /></th>
                    <th><fmt:message key="cita.acciones" /></th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cita" items="${listaCitas}">
                    <tr>
                        <td>${cita.fechaCita}</td>
                        <td>${cita.horaCita}</td>
                        <td>${cita.nombrePaciente}</td>
                        <td>${cita.nombreMedico}</td>
                        <td>${cita.nombreEspecialidad}</td>
                        <td>
                            <span class="badge-estado-${cita.estado.toLowerCase()}">${cita.estado}</span>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/views/citas?accion=detalle&id=${cita.id}" class="btn-saludboyaca" title="Ver Detalle" style="padding: 0.5rem 1rem; font-size: 0.875rem;">
                                <i class="fas fa-eye"></i>
                            </a>
                            <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA'}">
                                <a href="${pageContext.request.contextPath}/views/citas?accion=editar&id=${cita.id}" class="btn-saludboyaca" title="Editar" style="padding: 0.5rem 1rem; font-size: 0.875rem; background-color: var(--color-primario);">
                                    <i class="fas fa-edit"></i>
                                </a>
                            </c:if>
                            <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA' or usuarioLogueado.rol == 'MEDICO'}">
                                <c:if test="${cita.estado == 'PROGRAMADA' or cita.estado == 'CONFIRMADA'}">
                                    <a href="${pageContext.request.contextPath}/views/citas?accion=cambiar-estado&id=${cita.id}" class="btn-saludboyaca" title="Confirmar/Atender" style="padding: 0.5rem 1rem; font-size: 0.875rem; background-color: var(--color-verde);">
                                        <i class="fas fa-check"></i>
                                    </a>
                                </c:if>
                                <c:if test="${cita.estado == 'PROGRAMADA' or cita.estado == 'CONFIRMADA'}">
                                    <a href="${pageContext.request.contextPath}/views/citas?accion=cancelar&id=${cita.id}" class="btn-saludboyaca" title="Cancelar" style="padding: 0.5rem 1rem; font-size: 0.875rem; background-color: var(--color-rojo);" onclick="return confirm('¿Seguro que desea cancelar esta cita?')">
                                        <i class="fas fa-times"></i>
                                    </a>
                                </c:if>
                            </c:if>
                            <c:if test="${usuarioLogueado.rol == 'RECEPCIONISTA' or usuarioLogueado.rol == 'MEDICO'}">
                                <a href="${pageContext.request.contextPath}/views/citas?accion=imprimir&id=${cita.id}" class="btn-saludboyaca" title="Exportar PDF" style="padding: 0.5rem 1rem; font-size: 0.875rem; background-color: var(--color-celeste);">
                                    <i class="fas fa-file-pdf"></i>
                                </a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
