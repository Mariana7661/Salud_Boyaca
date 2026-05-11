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
    <title>Editar Cita - SaludBoyacá</title>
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
            <h1 style="color: var(--color-primario);">Editar Cita</h1>
            <a href="${pageContext.request.contextPath}/views/citas" style="background: #95A5A6; color: white; text-decoration: none; padding: 0.75rem 1.5rem; border-radius: 8px; font-weight: 600;">
                <i class="fas fa-arrow-left"></i> <fmt:message key="volver" />
            </a>
        </div>

        <div style="background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05);">
            <form action="citas" method="POST">
                <input type="hidden" name="id" value="${cita.id}">

                <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 1.5rem;">
                    <div class="form-group">
                        <label><fmt:message key="cita.paciente" /></label>
                        <select name="id_paciente" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                            <c:forEach var="p" items="${listaPacientes}">
                                <option value="${p.id}" ${p.id == cita.idPaciente ? 'selected' : ''}>${p.documento} - ${p.nombres} ${p.apellidos}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label><fmt:message key="cita.especialidad" /></label>
                        <select name="id_especialidad" id="especialidad" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                            <c:forEach var="e" items="${listaEspecialidades}">
                                <option value="${e.id}" ${e.id == cita.idEspecialidad ? 'selected' : ''}>${e.nombre}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label><fmt:message key="cita.medico" /></label>
                        <select name="id_medico" id="medico" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                            <c:forEach var="m" items="${listaMedicos}">
                                <option value="${m.id}" data-especialidad="${m.idEspecialidad}" ${m.id == cita.idMedico ? 'selected' : ''}>${m.nombres} ${m.apellidos} (${m.nombreEspecialidad})</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label><fmt:message key="cita.fecha" /></label>
                        <input type="date" name="fecha_cita" value="${cita.fechaCita}" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                    </div>

                    <div class="form-group">
                        <label><fmt:message key="cita.hora" /></label>
                        <select name="hora_cita" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                            <option value="08:00" ${cita.horaCita == '08:00' ? 'selected' : ''}>08:00</option>
                            <option value="08:30" ${cita.horaCita == '08:30' ? 'selected' : ''}>08:30</option>
                            <option value="09:00" ${cita.horaCita == '09:00' ? 'selected' : ''}>09:00</option>
                            <option value="09:30" ${cita.horaCita == '09:30' ? 'selected' : ''}>09:30</option>
                            <option value="10:00" ${cita.horaCita == '10:00' ? 'selected' : ''}>10:00</option>
                            <option value="10:30" ${cita.horaCita == '10:30' ? 'selected' : ''}>10:30</option>
                            <option value="11:00" ${cita.horaCita == '11:00' ? 'selected' : ''}>11:00</option>
                            <option value="11:30" ${cita.horaCita == '11:30' ? 'selected' : ''}>11:30</option>
                            <option value="14:00" ${cita.horaCita == '14:00' ? 'selected' : ''}>14:00</option>
                            <option value="14:30" ${cita.horaCita == '14:30' ? 'selected' : ''}>14:30</option>
                            <option value="15:00" ${cita.horaCita == '15:00' ? 'selected' : ''}>15:00</option>
                            <option value="15:30" ${cita.horaCita == '15:30' ? 'selected' : ''}>15:30</option>
                            <option value="16:00" ${cita.horaCita == '16:00' ? 'selected' : ''}>16:00</option>
                            <option value="16:30" ${cita.horaCita == '16:30' ? 'selected' : ''}>16:30</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label><fmt:message key="cita.estado" /></label>
                        <select name="estado" required style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">
                            <option value="PROGRAMADA" ${cita.estado == 'PROGRAMADA' ? 'selected' : ''}>PROGRAMADA</option>
                            <option value="CONFIRMADA" ${cita.estado == 'CONFIRMADA' ? 'selected' : ''}>CONFIRMADA</option>
                            <option value="ATENDIDA" ${cita.estado == 'ATENDIDA' ? 'selected' : ''}>ATENDIDA</option>
                            <option value="CANCELADA" ${cita.estado == 'CANCELADA' ? 'selected' : ''}>CANCELADA</option>
                        </select>
                    </div>
                </div>

                <div class="form-group" style="margin-top: 1.5rem;">
                    <label><fmt:message key="cita.motivo" /></label>
                    <textarea name="motivo" rows="4" style="width: 100%; padding: 0.875rem 1rem; border: 2px solid #BDC3C7; border-radius: 8px;">${cita.motivo}</textarea>
                </div>

                <div style="display: flex; gap: 1rem; margin-top: 2rem;">
                    <button type="submit" class="btn-saludboyaca" style="padding: 1rem 2rem; font-size: 1.1rem;">
                        <i class="fas fa-save"></i> Guardar Cambios
                    </button>
                    <a href="${pageContext.request.contextPath}/views/citas" class="btn-saludboyaca" style="background: #95A5A6; padding: 1rem 2rem; font-size: 1.1rem;">
                        <fmt:message key="cancelar" />
                    </a>
                </div>
            </form>
        </div>
    </div>

    <script>
        document.getElementById('especialidad').addEventListener('change', function() {
            const especialidadId = this.value;
            const medicoSelect = document.getElementById('medico');
            const options = medicoSelect.querySelectorAll('option');
            
            options.forEach(option => {
                if (option.value === '') {
                    option.style.display = 'block';
                } else if (especialidadId === '' || option.dataset.especialidad === especialidadId) {
                    option.style.display = 'block';
                } else {
                    option.style.display = 'none';
                }
            });
            
            medicoSelect.value = '';
        });
    </script>
</body>
</html>
