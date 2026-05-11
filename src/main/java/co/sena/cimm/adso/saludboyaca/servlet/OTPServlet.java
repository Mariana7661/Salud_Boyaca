package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.OTPTokenDAO;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/verificar-otp")
public class OTPServlet extends HttpServlet {
    
    private OTPTokenDAO otpDAO = new OTPTokenDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioPendiente");
        String codigoIngresado = request.getParameter("codigo");

        if (usuario != null && codigoIngresado != null) {
            try {
                if (otpDAO.validarToken(usuario.getId(), codigoIngresado)) {
                    // Si el código es correcto, el usuario ya está logueado oficialmente
                    session.setAttribute("usuarioLogueado", usuario);
                    session.removeAttribute("usuarioPendiente");
                    response.sendRedirect(request.getContextPath() + "/views/dashboard");
                } else {
                    request.setAttribute("error", "Código incorrecto o expirado");
                    request.getRequestDispatcher("verificar_otp.jsp").forward(request, response);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                response.sendRedirect("index.jsp?error=db");
            }
        } else {
            response.sendRedirect("index.jsp");
        }
    }
}