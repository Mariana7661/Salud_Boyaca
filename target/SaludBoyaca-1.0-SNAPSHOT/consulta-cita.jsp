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
    <title><fmt:message key="consulta.citas.title" /> - SaludBoyacá</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <div style="background: white; padding: 1rem 2rem; box-shadow: 0 2px 5px rgba(0,0,0,0.05);">
        <div style="display: flex; justify-content: space-between; align-items: center;">
            <div style="font-size: 1.5rem; font-weight: 700; color: var(--color-primario);">
                <i class="fas fa-heartbeat"></i> SaludBoyacá
            </div>
            <div class="language-selector" style="margin-bottom: 0;">
                <a href="${pageContext.request.contextPath}/language?lang=es" style="color: var(--color-primario);">🇨🇴 ES</a>
                <a href="${pageContext.request.contextPath}/language?lang=en" style="color: var(--color-primario);">🇺🇸 EN</a>
                <a href="${pageContext.request.contextPath}/language?lang=it" style="color: var(--color-primario);">🇮🇹 IT</a>
            </div>
        </div>
    </div>

    <div class="login-wrapper">
        <div class="login-card">
            <div class="login-logo">
                <i class="fas fa-calendar-alt"></i> <fmt:message key="consulta.citas.title" />
            </div>

            <c:if test="${not empty error}">
                <p style="color: var(--color-rojo); text-align: center; margin-bottom: 1rem; font-weight: 500;">
                    ${error}
                </p>
            </c:if>

            <form action="consulta-cita" method="POST">
                <div class="form-group">
                    <label><i class="fas fa-id-card"></i> <fmt:message key="documento" /></label>
                    <input type="text" name="documento" required placeholder="<fmt:message key="documento.placeholder" />">
                </div>

                <div class="form-group">
                    <label><i class="fas fa-shield-alt"></i> <fmt:message key="captcha" /></label>
                    <div style="display: flex; gap: 1rem; align-items: center;">
                        <img src="consulta-cita?accion=captcha" alt="CAPTCHA" style="border: 2px solid #BDC3C7; border-radius: 8px; cursor: pointer;" onclick="this.src='consulta-cita?accion=captcha&' + Math.random()">
                        <input type="text" name="captcha" required placeholder="<fmt:message key="captcha.placeholder" />" style="flex: 1;">
                    </div>
                </div>

                <button type="submit" class="btn-saludboyaca" style="width: 100%; padding: 1rem; font-size: 1.1rem;">
                    <fmt:message key="consultar" />
                </button>
            </form>

            <c:if test="${not empty citas}">
                <div style="margin-top: 2rem;">
                    <h2 style="color: var(--color-primario); text-align: center; margin-bottom: 1rem;">
                        <fmt:message key="citas.encontradas" />
                    </h2>
                    <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 1rem;">
                        <c:forEach var="cita" items="${citas}">
                            <div class="otp-card" style="border-top: 4px solid var(--color-primario);">
                                <div style="padding: 1.5rem;">
                                    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1rem;">
                                        <h3 style="color: var(--color-primario); margin: 0;">
                                            <i class="fas fa-calendar-check"></i> Cita
                                        </h3>
                                        <span class="badge-estado-${cita.estado.toLowerCase()}">${cita.estado}</span>
                                    </div>
                                    <div style="margin-bottom: 0.5rem;">
                                        <i class="fas fa-calendar"></i> <strong><fmt:message key="cita.fecha" />:</strong> ${cita.fechaCita}
                                    </div>
                                    <div style="margin-bottom: 0.5rem;">
                                        <i class="fas fa-clock"></i> <strong><fmt:message key="cita.hora" />:</strong> ${cita.horaCita}
                                    </div>
                                    <div style="margin-bottom: 0.5rem;">
                                        <i class="fas fa-user-md"></i> <strong><fmt:message key="cita.medico" />:</strong> ${cita.nombreMedico}
                                    </div>
                                    <div style="margin-bottom: 1rem;">
                                        <i class="fas fa-stethoscope"></i> <strong><fmt:message key="cita.especialidad" />:</strong> ${cita.nombreEspecialidad}
                                    </div>
                                    <c:if test="${cita.estado == 'PROGRAMADA' or cita.estado == 'CONFIRMADA'}">
                                        <a href="citas?accion=imprimir&id=${cita.id}" class="btn-saludboyaca" style="width: 100%; text-align: center; background-color: var(--color-celeste);">
                                            <i class="fas fa-file-pdf"></i> Descargar Comprobante PDF
                                        </a>
                                    </c:if>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>
            </c:if>

            <c:if test="${empty citas and not empty param.documento}">
                <p style="text-align: center; color: #7F8C8D; margin-top: 2rem;">
                    <fmt:message key="consulta.no.encontrado" />
                </p>
            </c:if>

            <div class="login-links">
                <a href="index.jsp"><fmt:message key="volver.login" /></a>
            </div>
        </div>
    </div>
</body>
</html>
