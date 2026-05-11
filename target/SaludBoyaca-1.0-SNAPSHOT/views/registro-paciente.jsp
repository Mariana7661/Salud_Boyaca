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
    <title><fmt:message key="nuevo.paciente" /> - SaludBoyacá</title>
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
            <h1 style="color: var(--color-primario);"><fmt:message key="nuevo.paciente" /></h1>
        </div>

        <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); max-width: 600px;">
            <form action="pacientes" method="POST">
                <div class="form-group">
                    <label><fmt:message key="label.documento" /></label>
                    <input type="text" name="documento" required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.nombres" /></label>
                    <input type="text" name="nombres" required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.apellidos" /></label>
                    <input type="text" name="apellidos" required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.fecha.nacimiento" /></label>
                    <input type="date" name="fecha_nacimiento" required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.eps" /></label>
                    <input type="text" name="eps" placeholder="Ej: Nueva EPS, Sanitas..." required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.vereda" /></label>
                    <input type="text" name="vereda_barrio" placeholder="Ej: Vereda Monquirá" required>
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.telefono" /></label>
                    <input type="tel" name="telefono">
                </div>
                <div class="form-group">
                    <label><fmt:message key="label.email" /></label>
                    <input type="email" name="email">
                </div>
                <div style="display: flex; gap: 1rem; margin-top: 1.5rem;">
                    <button type="submit" class="btn-saludboyaca" style="padding: 1rem 2rem; font-size: 1.1rem;">
                        <i class="fas fa-save"></i> <fmt:message key="btn.guardar" />
                    </button>
                    <a href="${pageContext.request.contextPath}/views/pacientes" class="btn-saludboyaca" style="background: #95A5A6; padding: 1rem 2rem; font-size: 1.1rem;">
                        <fmt:message key="btn.cancelar" />
                    </a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
