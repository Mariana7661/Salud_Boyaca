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
    <title><fmt:message key="login.title" /></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <div class="login-wrapper">
        <div class="login-card">
            <div class="login-logo">
                <i class="fas fa-heartbeat"></i> SaludBoyacá
            </div>
            
            <div class="language-selector">
                <a href="${pageContext.request.contextPath}/language?lang=es">🇨🇴 ES</a>
                <a href="${pageContext.request.contextPath}/language?lang=en">🇺🇸 EN</a>
                <a href="${pageContext.request.contextPath}/language?lang=it">🇮🇹 IT</a>
            </div>
            
            <c:if test="${not empty error}">
                <p style="color: #E74C3C; text-align: center; margin-bottom: 1rem; font-weight: 500;">
                    <fmt:message key="login.error" />
                </p>
            </c:if>

            <form action="login" method="POST">
                <div class="form-group">
                    <label><i class="fas fa-user"></i> <fmt:message key="login.user" /></label>
                    <input type="text" name="username" required placeholder="Ingrese su usuario">
                </div>
                
                <div class="form-group">
                    <label><i class="fas fa-lock"></i> <fmt:message key="login.pass" /></label>
                    <input type="password" name="password" required placeholder="Ingrese su contraseña">
                </div>
                
                <button type="submit" class="btn-saludboyaca" style="width: 100%; padding: 1rem; font-size: 1.1rem;">
                    <fmt:message key="login.button" />
                </button>
            </form>
            
            <div class="login-links">
                <a href="${pageContext.request.contextPath}/consulta-cita">Consulta de cita</a>
            </div>
        </div>
    </div>
</body>
</html>