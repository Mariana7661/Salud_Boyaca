package co.sena.cimm.adso.saludboyaca.servlet;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;

import co.sena.cimm.adso.saludboyaca.dto.Cita;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import co.sena.cimm.adso.saludboyaca.dao.CitaDAO;
import co.sena.cimm.adso.saludboyaca.dao.EspecialidadDAO;
import co.sena.cimm.adso.saludboyaca.dao.PacienteDAO;
import co.sena.cimm.adso.saludboyaca.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/views/citas")
public class CitaServlet extends HttpServlet {

    private CitaDAO citaDAO = new CitaDAO();
    private PacienteDAO pacienteDAO = new PacienteDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private EspecialidadDAO espDAO = new EspecialidadDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        String accion = request.getParameter("accion");
        String estadoBusqueda = request.getParameter("estado");

        if ("finalizar".equals(accion) || "cancelar".equals(accion) || "cambiar-estado".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nuevoEstado;
            if ("cancelar".equals(accion)) {
                nuevoEstado = "CANCELADA";
            } else {
                nuevoEstado = "ATENDIDA";
            }
            citaDAO.cambiarEstado(id, nuevoEstado);
            response.sendRedirect(request.getContextPath() + "/views/citas");
            return;
        }

        if ("imprimir".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Cita citaUnica = citaDAO.buscarCitasPorId(id);
            generarComprobantePDF(response, citaUnica);
            return;
        }

        if ("exportar-dia".equals(accion)) {
            Integer idMedicoExport = null;
            if (usuario != null && "MEDICO".equals(usuario.getRol())) {
                idMedicoExport = usuario.getId();
            }
            List<Cita> citasDia = citaDAO.listarCitasPorFecha(new Date(), idMedicoExport);
            generarListaCitasPDF(response, citasDia, usuario != null ? usuario.getNombres() + " " + usuario.getApellidos() : "General");
            return;
        }

        if ("nuevo".equals(accion)) {
            request.setAttribute("listaPacientes", pacienteDAO.listarPacientes());
            request.setAttribute("listaMedicos", usuarioDAO.listarMedicos());
            request.setAttribute("listaEspecialidades", espDAO.listarTodas());
            request.getRequestDispatcher("/views/agendar-cita.jsp").forward(request, response);
            return;
        }

        if ("editar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Cita cita = citaDAO.buscarCitasPorId(id);
            request.setAttribute("cita", cita);
            request.setAttribute("listaPacientes", pacienteDAO.listarPacientes());
            request.setAttribute("listaMedicos", usuarioDAO.listarMedicos());
            request.setAttribute("listaEspecialidades", espDAO.listarTodas());
            request.getRequestDispatcher("/views/editar-cita.jsp").forward(request, response);
            return;
        }

        List<Cita> lista;
        Integer idMedico = null;
        if (usuario != null && "MEDICO".equals(usuario.getRol())) {
            idMedico = usuario.getId();
        }

        if (estadoBusqueda != null && !estadoBusqueda.isEmpty()) {
            lista = citaDAO.buscarCitas(null, null, estadoBusqueda);
        } else {
            lista = citaDAO.listarCitas();
        }

        // Si es médico, filtramos la lista para que solo vea sus citas
        if (idMedico != null) {
            final Integer finalIdMedico = idMedico;
            lista.removeIf(c -> c.getIdMedico() != finalIdMedico);
        }

        request.setAttribute("listaCitas", lista);
        request.getRequestDispatcher("/views/citas.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        Cita c = new Cita();
        
        if (idStr != null && !idStr.isEmpty()) {
            c.setId(Integer.parseInt(idStr));
        }
        
        try {
            c.setIdPaciente(Integer.parseInt(request.getParameter("id_paciente")));
            c.setIdMedico(Integer.parseInt(request.getParameter("id_medico")));
            c.setIdEspecialidad(Integer.parseInt(request.getParameter("id_especialidad")));
            c.setHoraCita(request.getParameter("hora_cita"));
            c.setMotivo(request.getParameter("motivo"));

            String fechaStr = request.getParameter("fecha_cita");
            if (fechaStr != null && !fechaStr.isEmpty()) {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                c.setFechaCita(sdf.parse(fechaStr));
                
                if (idStr == null || idStr.isEmpty()) {
                    Date hoy = new Date();
                    if (c.getFechaCita().before(hoy) && !sdf.format(c.getFechaCita()).equals(sdf.format(hoy))) {
                        request.setAttribute("error", "Error: No se pueden agendar citas para fechas pasadas.");
                        doGet(request, response);
                        return;
                    }
                }
            }
            
            if (idStr != null && !idStr.isEmpty()) {
                c.setEstado(request.getParameter("estado"));
                if (citaDAO.actualizarCita(c)) {
                    response.sendRedirect(request.getContextPath() + "/views/citas");
                } else {
                    request.setAttribute("error", "No se pudo actualizar la cita");
                    doGet(request, response);
                }
            } else {
                Usuario uLog = (Usuario) request.getSession().getAttribute("usuarioLogueado");
                c.setIdRegistradoPor(uLog != null ? uLog.getId() : 1);
                if (citaDAO.insertarCita(c)) {
                    response.sendRedirect(request.getContextPath() + "/views/citas");
                } else {
                    request.setAttribute("error", "No se pudo agendar la cita");
                    doGet(request, response);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error en el formato de los datos: " + e.getMessage());
            doGet(request, response);
        }
    }
    
    private void generarComprobantePDF(HttpServletResponse response, Cita cita) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=comprobante_cita_" + cita.getId() + ".pdf");
        
        try (OutputStream out = response.getOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();
            
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
            
            Paragraph title = new Paragraph("Comprobante de Cita Médica", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" "));
            
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            
            table.addCell(new Phrase("Paciente:", headerFont));
            table.addCell(new Phrase(cita.getNombrePaciente(), normalFont));
            
            table.addCell(new Phrase("Médico:", headerFont));
            table.addCell(new Phrase(cita.getNombreMedico(), normalFont));
            
            table.addCell(new Phrase("Especialidad:", headerFont));
            table.addCell(new Phrase(cita.getNombreEspecialidad(), normalFont));
            
            table.addCell(new Phrase("Fecha:", headerFont));
            table.addCell(new Phrase(cita.getFechaCita().toString(), normalFont));
            
            table.addCell(new Phrase("Hora:", headerFont));
            table.addCell(new Phrase(cita.getHoraCita(), normalFont));
            
            table.addCell(new Phrase("Motivo:", headerFont));
            table.addCell(new Phrase(cita.getMotivo(), normalFont));
            
            table.addCell(new Phrase("Estado:", headerFont));
            table.addCell(new Phrase(cita.getEstado(), normalFont));
            
            document.add(table);
            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }

    private void generarListaCitasPDF(HttpServletResponse response, List<Cita> citas, String nombreMedico) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=citas_dia_" + new java.text.SimpleDateFormat("yyyyMMdd").format(new Date()) + ".pdf");
        
        try (OutputStream out = response.getOutputStream()) {
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, out);
            document.open();
            
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
            
            Paragraph title = new Paragraph("Lista de Citas del Día - " + nombreMedico, titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("Fecha: " + new java.text.SimpleDateFormat("dd/MM/yyyy").format(new Date())));
            document.add(new Paragraph(" "));
            
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{15, 30, 20, 20, 15});
            
            table.addCell(new Phrase("Hora", headerFont));
            table.addCell(new Phrase("Paciente", headerFont));
            table.addCell(new Phrase("Especialidad", headerFont));
            table.addCell(new Phrase("Motivo", headerFont));
            table.addCell(new Phrase("Estado", headerFont));
            
            for (Cita c : citas) {
                table.addCell(new Phrase(c.getHoraCita(), normalFont));
                table.addCell(new Phrase(c.getNombrePaciente(), normalFont));
                table.addCell(new Phrase(c.getNombreEspecialidad(), normalFont));
                table.addCell(new Phrase(c.getMotivo(), normalFont));
                table.addCell(new Phrase(c.getEstado(), normalFont));
            }
            
            document.add(table);
            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }
}