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
    <title><fmt:message key="nav.horarios" /> - SaludBoyacá</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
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
                <a href="${pageContext.request.contextPath}/views/horarios" style="color: white; text-decoration: none; font-weight: 500; border-bottom: 2px solid white;">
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
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="section-title mb-0" style="color: var(--color-primario);"><fmt:message key="horario.lista.titulo"/></h2>
            <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#modalHorario" onclick="limpiarModal()">
                <i class="fas fa-plus-circle"></i> <fmt:message key="horario.nuevo"/>
            </button>
        </div>

    <c:if test="${not empty param.mensaje}">
        <div class="alert alert-exito alert-dismissible fade show">${param.mensaje}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
    </c:if>
    <c:if test="${not empty param.error}">
        <div class="alert alert-error alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
    </c:if>

    <div class="card">
        <div class="card-header-custom">
            <i class="bi bi-clock-history me-2"></i> <fmt:message key="horario.lista.titulo"/>
        </div>
        <div class="card-body p-0">
            <div class="table-responsive">
                <table class="table table-hover mb-0">
                    <thead>
                        <tr>
                            <th><fmt:message key="horario.id"/></th>
                            <th><fmt:message key="horario.medico"/></th>
                            <th><fmt:message key="horario.dia"/></th>
                            <th><fmt:message key="horario.hora_inicio"/></th>
                            <th><fmt:message key="horario.hora_fin"/></th>
                            <th><fmt:message key="horario.max_citas"/></th>
                            <th><fmt:message key="accion.acciones"/></th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="h" items="${listaHorarios}">
                            <c:set var="nombreMedico" value="Médico ID: ${h.idMedico}" />
                            <c:forEach var="m" items="${medicos}">
                                <c:if test="${m.id == h.idMedico}">
                                    <c:set var="nombreMedico" value="${m.nombres} ${m.apellidos}" />
                                </c:if>
                            </c:forEach>
                            <tr>
                                <td>${h.id}</td>
                                <td>${nombreMedico} (ID: ${h.idMedico})</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${h.diaSemana == 1}"><fmt:message key="horario.dia.lunes"/></c:when>
                                        <c:when test="${h.diaSemana == 2}"><fmt:message key="horario.dia.martes"/></c:when>
                                        <c:when test="${h.diaSemana == 3}"><fmt:message key="horario.dia.miercoles"/></c:when>
                                        <c:when test="${h.diaSemana == 4}"><fmt:message key="horario.dia.jueves"/></c:when>
                                        <c:when test="${h.diaSemana == 5}"><fmt:message key="horario.dia.viernes"/></c:when>
                                        <c:when test="${h.diaSemana == 6}"><fmt:message key="horario.dia.sabado"/></c:when>
                                        <c:when test="${h.diaSemana == 7}"><fmt:message key="horario.dia.domingo"/></c:when>
                                        <c:otherwise>${h.diaSemana}</c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${h.horaInicio}${empty h.horaInicio ? '' : ''}</td>
                                <td>${h.horaFin}${empty h.horaFin ? '' : ''}</td>
                                <td>${h.maxCitas}</td>
                                <td>
                                    <button class="btn btn-sm btn-primary" title="<fmt:message key="accion.editar"/>" 
                                            data-bs-toggle="modal" data-bs-target="#modalHorario"
                                            onclick="cargarDatosModal(${h.id}, ${h.idMedico}, ${h.diaSemana}, '${h.horaInicio}', '${h.horaFin}', ${h.maxCitas})">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <button class="btn btn-sm btn-danger" title="<fmt:message key="accion.eliminar"/>" 
                                            data-bs-toggle="modal" data-bs-target="#modalEliminar"
                                            data-id="${h.id}" data-nombre="${nombreMedico} - ${h.diaSemana}">
                                        <i class="bi bi-trash"></i>
                                    </button>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty listaHorarios}">
                            <tr>
                                <td colspan="7" class="text-center text-muted"><fmt:message key="horario.lista.vacia"/></td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<!-- ==================== MODAL PARA CREAR/EDITAR HORARIO ==================== -->
<div class="modal fade" id="modalHorario" tabindex="-1" aria-labelledby="modalHorarioLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <form id="horarioForm" action="${pageContext.request.contextPath}/views/horarios" method="post">
                <!-- Campos ocultos para la acción y el id (solo en edición) -->
                <input type="hidden" name="accion" id="accion" value="insertar">
                <input type="hidden" name="id" id="editId" value="">
                <div class="modal-header">
                    <h5 class="modal-title" id="modalHorarioLabel"><fmt:message key="horario.nuevo"/></h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label"><fmt:message key="horario.label.medico"/></label>
                        <select name="idMedico" id="idMedico" class="form-select" required>
                            <option value=""><fmt:message key="horario.seleccionar.medico"/></option>
                            <c:forEach var="m" items="${medicos}">
                                <option value="${m.id}">${m.nombres} ${m.apellidos}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label"><fmt:message key="horario.label.dia"/></label>
                        <select name="diaSemana" id="diaSemana" class="form-select" required>
                            <option value="1"><fmt:message key="horario.dia.lunes"/></option>
                            <option value="2"><fmt:message key="horario.dia.martes"/></option>
                            <option value="3"><fmt:message key="horario.dia.miercoles"/></option>
                            <option value="4"><fmt:message key="horario.dia.jueves"/></option>
                            <option value="5"><fmt:message key="horario.dia.viernes"/></option>
                            <option value="6"><fmt:message key="horario.dia.sabado"/></option>
                            <option value="7"><fmt:message key="horario.dia.domingo"/></option>
                        </select>
                    </div>
                    <div class="row">
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label"><fmt:message key="horario.label.hora_inicio"/></label>
                                <input type="time" name="horaInicio" id="horaInicio" class="form-control" required>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label class="form-label"><fmt:message key="horario.label.hora_fin"/></label>
                                <input type="time" name="horaFin" id="horaFin" class="form-control" required>
                            </div>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label"><fmt:message key="horario.label.max_citas"/></label>
                        <input type="number" name="maxCitas" id="maxCitas" class="form-control" required min="1">
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal"><fmt:message key="accion.cancelar"/></button>
                    <button type="submit" class="btn btn-success"><fmt:message key="accion.guardar"/></button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- ==================== MODAL PARA CONFIRMAR ELIMINACIÓN ==================== -->
<div class="modal fade" id="modalEliminar" tabindex="-1" aria-labelledby="modalEliminarLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header bg-danger text-white">
                <h5 class="modal-title" id="modalEliminarLabel"><i class="bi bi-exclamation-triangle-fill"></i> <fmt:message key="accion.confirmar.eliminar"/></h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <p><fmt:message key="horario.confirmar.eliminar.pregunta"/></p>
                <p class="fw-bold" id="deleteInfo"></p>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal"><fmt:message key="accion.cancelar"/></button>
                <a href="#" id="confirmDeleteBtn" class="btn btn-danger"><fmt:message key="accion.eliminar"/></a>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    // Limpiar modal para nuevo horario
    function limpiarModal() {
        document.getElementById('horarioForm').reset();
        document.getElementById('accion').value = 'insertar';
        document.getElementById('editId').value = '';
        document.getElementById('modalHorarioLabel').innerText = '<fmt:message key="horario.nuevo"/>';
    }

    // Cargar datos en el modal para editar
    function cargarDatosModal(id, idMedico, diaSemana, horaInicio, horaFin, maxCitas) {
        document.getElementById('accion').value = 'actualizar';
        document.getElementById('editId').value = id;
        document.getElementById('idMedico').value = idMedico;
        document.getElementById('diaSemana').value = diaSemana;
        document.getElementById('horaInicio').value = horaInicio;
        document.getElementById('horaFin').value = horaFin;
        document.getElementById('maxCitas').value = maxCitas;
        document.getElementById('modalHorarioLabel').innerText = '<fmt:message key="horario.editar"/>';
    }

    // Manejar modal de eliminación
    const deleteModal = document.getElementById('modalEliminar');
    if (deleteModal) {
        deleteModal.addEventListener('show.bs.modal', function(event) {
            const button = event.relatedTarget;
            const id = button.getAttribute('data-id');
            const nombre = button.getAttribute('data-nombre');
            const confirmBtn = document.getElementById('confirmDeleteBtn');
            const infoSpan = document.getElementById('deleteInfo');
            infoSpan.textContent = nombre;
            confirmBtn.href = '${pageContext.request.contextPath}/views/horarios?accion=eliminar&id=' + id;
        });
    }
</script>
</body>
</html>