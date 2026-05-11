<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Editar Paciente - SaludBoyacá</title>
    <style>
        body { font-family: sans-serif; background: #f4f7f6; display: flex; justify-content: center; padding: 20px; }
        .form-card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); width: 100%; max-width: 500px; border-top: 5px solid #39A900; }
        h2 { color: #1A5276; text-align: center; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        .btn-save { background: #1A5276; color: white; border: none; padding: 12px; width: 100%; border-radius: 4px; cursor: pointer; font-size: 16px; margin-top: 10px; }
        .btn-save:hover { background: #39A900; }
        .btn-back { display: block; text-align: center; margin-top: 15px; color: #666; text-decoration: none; font-size: 14px; }
    </style>
</head>
<body>
    <div class="form-card">
        <h2>Editar Paciente</h2>
        <form action="pacientes" method="POST">
            <input type="hidden" name="id" value="${paciente.id}">
            <input type="hidden" name="accion" value="actualizar">

            <div class="form-group">
                <label>Documento:</label>
                <input type="text" name="documento" value="${paciente.documento}" required>
            </div>
            <div class="form-group">
                <label>Nombres:</label>
                <input type="text" name="nombres" value="${paciente.nombres}" required>
            </div>
            <div class="form-group">
                <label>Apellidos:</label>
                <input type="text" name="apellidos" value="${paciente.apellidos}" required>
            </div>
            <div class="form-group">
                <label>Fecha de Nacimiento:</label>
                <input type="date" name="fecha_nacimiento" value="${paciente.fechaNacimiento}" required>
            </div>
            <div class="form-group">
                <label>EPS:</label>
                <input type="text" name="eps" value="${paciente.eps}" required>
            </div>
            <div class="form-group">
                <label>Vereda o Barrio:</label>
                <input type="text" name="vereda_barrio" value="${paciente.veredaBarrio}" required>
            </div>
            <div class="form-group">
                <label>Teléfono:</label>
                <input type="tel" name="telefono" value="${paciente.telefono}">
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" value="${paciente.email}">
            </div>

            <button type="submit" class="btn-save">Guardar Cambios</button>
            <a href="${pageContext.request.contextPath}/views/pacientes" class="btn-back">Cancelar y volver</a>
        </form>
    </div>
</body>
</html>