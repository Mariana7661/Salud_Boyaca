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
    <title>Registrar Usuario - SaludBoyacá</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <nav class="navbar-saludboyaca">
        <div style="display: flex; align-items: center; gap: 1rem;">
            <div style="font-size: 1.5rem; font-weight: 700;">
                <i class="fas fa-heartbeat"></i> SaludBoyacá
            </div>
        </div>
    </nav>

    <div class="dashboard-container">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
            <h1 style="color: var(--color-primario);"><fmt:message key="registro.usuario.title" /></h1>
            <a href="${pageContext.request.contextPath}/views/usuarios" style="background: #95A5A6; color: white; text-decoration: none; padding: 0.75rem 1.5rem; border-radius: 8px; font-weight: 600;">
                <i class="fas fa-arrow-left"></i> <fmt:message key="volver" />
            </a>
        </div>

        <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); max-width: 800px; margin: 0 auto;">
            <c:if test="${not empty error}">
                <div style="background-color: #f8d7da; color: #721c24; padding: 1rem; border-radius: 4px; margin-bottom: 1.5rem; border: 1px solid #f5c6cb;">
                    <i class="fas fa-exclamation-circle"></i> ${error}
                </div>
            </c:if>
            <form action="usuarios" method="POST">
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.nombres" /></label>
                        <input type="text" name="nombres" required style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.apellidos" /></label>
                        <input type="text" name="apellidos" required style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.documento" /></label>
                        <input type="text" name="documento" required style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.email" /></label>
                        <input type="email" name="email" required style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.rol" /></label>
                        <select name="rol" id="rolSelector" required style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;" onchange="toggleEspecialidad()">
                            <option value="RECEPCIONISTA">Recepcionista</option>
                            <option value="MEDICO">Médico</option>
                            <option value="ENFERMERO">Enfermero</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.telefono" /></label>
                        <input type="tel" name="telefono" style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                </div>

                <div id="sectionMedico" style="display: none; margin-top: 1.5rem; border-top: 1px solid #eee; padding-top: 1.5rem; display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.especialidad" /></label>
                        <select name="especialidad" style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                            <option value=""><fmt:message key="seleccionar.especialidad" /></option>
                            <c:forEach var="e" items="${listaEspecialidades}">
                                <option value="${e.nombre}">${e.nombre}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label><fmt:message key="registro.usuario.tarjeta" /></label>
                        <input type="text" name="tarjeta_profesional" style="width: 100%; padding: 0.8rem; border: 1px solid #ddd; border-radius: 4px;">
                    </div>
                </div>

                <div style="margin-top: 2rem; text-align: right;">
                    <p style="font-size: 0.9em; color: #7f8c8d; margin-bottom: 1rem;">
                        <fmt:message key="registro.usuario.ayuda" />
                    </p>
                    <button type="submit" class="btn-saludboyaca" style="padding: 1rem 3rem;">
                        <i class="fas fa-save"></i> <fmt:message key="btn.guardar.usuario" />
                    </button>
                </div>
            </form>
        </div>
    </div>

    <script>
        function toggleEspecialidad() {
            const rol = document.getElementById('rolSelector').value;
            const section = document.getElementById('sectionMedico');
            if (rol === 'MEDICO') {
                section.style.display = 'grid';
            } else {
                section.style.display = 'none';
            }
        }
    </script>
</body>
</html>
