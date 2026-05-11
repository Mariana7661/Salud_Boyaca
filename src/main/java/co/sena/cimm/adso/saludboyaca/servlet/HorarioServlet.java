package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.HorarioDAO;
import co.sena.cimm.adso.saludboyaca.dao.UsuarioDAO;
import co.sena.cimm.adso.saludboyaca.dto.Horario;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalTime;
import java.util.List;

@WebServlet("/views/horarios")
public class HorarioServlet extends HttpServlet {
    private HorarioDAO horarioDAO = new HorarioDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogueado") : null;
        
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/index.jsp?error=access");
            return;
        }
        
        String rol = usuario.getRol();
        if (!"RECEPCIONISTA".equals(rol) && !"MEDICO".equals(rol)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "No tiene permisos");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                listarHorarios(request, response);
                break;
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "eliminar":
                eliminarHorario(request, response);
                break;
            default:
                listarHorarios(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "insertar";
        switch (accion) {
            case "insertar":
                insertarHorario(request, response);
                break;
            case "actualizar":
                actualizarHorario(request, response);
                break;
            default:
                listarHorarios(request, response);
        }
    }

    private void listarHorarios(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Horario> horarios = horarioDAO.obtenerTodos();
        request.setAttribute("listaHorarios", horarios);
        // Cargar médicos para mostrar sus nombres en la tabla
        request.setAttribute("medicos", usuarioDAO.obtenerPorRol("MEDICO"));
        request.getRequestDispatcher("/views/horarios.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        cargarMedicos(request);
        request.getRequestDispatcher("/views/horarios.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            Horario horario = horarioDAO.obtenerPorId(id);
            if (horario == null) {
                request.setAttribute("error", "Horario no encontrado");
                listarHorarios(request, response);
                return;
            }
            request.setAttribute("horario", horario);
            cargarMedicos(request);
            request.getRequestDispatcher("/views/horarios.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar");
        }
    }

    private void eliminarHorario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            boolean exito = horarioDAO.eliminar(id);
            if (exito) {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar&mensaje=Horario eliminado correctamente");
            } else {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar&error=No se pudo eliminar el horario");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar");
        }
    }

    private void insertarHorario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            int idMedico = Integer.parseInt(request.getParameter("idMedico"));
            int diaSemana = Integer.parseInt(request.getParameter("diaSemana"));
            LocalTime horaInicio = LocalTime.parse(request.getParameter("horaInicio"));
            LocalTime horaFin = LocalTime.parse(request.getParameter("horaFin"));
            int maxCitas = Integer.parseInt(request.getParameter("maxCitas"));

            // Validar solapamiento
            if (horarioDAO.existeHorario(idMedico, diaSemana, horaInicio, horaFin)) {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=nuevo&error=Ya existe un horario que se solapa con este rango de horas.");
                return;
            }

            Horario h = new Horario();
            h.setIdMedico(idMedico);
            h.setDiaSemana(diaSemana);
            h.setHoraInicio(horaInicio);
            h.setHoraFin(horaFin);
            h.setMaxCitas(maxCitas);

            boolean exito = horarioDAO.insertar(h);
            if (exito) {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar&mensaje=Horario registrado correctamente");
            } else {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=nuevo&error=Error al guardar el horario");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/views/horarios?accion=nuevo&error=Datos inválidos");
        }
    }

    private void actualizarHorario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            int idMedico = Integer.parseInt(request.getParameter("idMedico"));
            int diaSemana = Integer.parseInt(request.getParameter("diaSemana"));
            LocalTime horaInicio = LocalTime.parse(request.getParameter("horaInicio"));
            LocalTime horaFin = LocalTime.parse(request.getParameter("horaFin"));
            int maxCitas = Integer.parseInt(request.getParameter("maxCitas"));

            // Validar solapamiento excluyendo el horario actual
            if (horarioDAO.existeHorarioExcepto(id, idMedico, diaSemana, horaInicio, horaFin)) {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=editar&id=" + id + "&error=Ya existe otro horario que se solapa con este rango.");
                return;
            }

            Horario h = new Horario();
            h.setId(id);
            h.setIdMedico(idMedico);
            h.setDiaSemana(diaSemana);
            h.setHoraInicio(horaInicio);
            h.setHoraFin(horaFin);
            h.setMaxCitas(maxCitas);

            boolean exito = horarioDAO.actualizar(h);
            if (exito) {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=listar&mensaje=Horario actualizado correctamente");
            } else {
                response.sendRedirect(request.getContextPath() + "/views/horarios?accion=editar&id=" + id + "&error=Error al actualizar");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/HorarioServlet?accion=listar&error=Datos inválidos");
        }
    }

    private void cargarMedicos(HttpServletRequest request) {
        request.setAttribute("medicos", usuarioDAO.obtenerPorRol("MEDICO"));
    }
}