package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.UsuarioDAO;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import co.sena.cimm.adso.saludboyaca.dao.OTPTokenDAO;
import co.sena.cimm.adso.saludboyaca.util.EmailService;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    // Agrupamos todos los DAO y Servicios al inicio
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private OTPTokenDAO otpDAO = new OTPTokenDAO();
    private EmailService emailService = new EmailService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String userParam = request.getParameter("username");
        String passParam = request.getParameter("password");

        // 1. Validamos las credenciales contra la BD
        Usuario usuario = usuarioDAO.validarLogin(userParam, passParam);

        if (usuario != null) {
            try {
                // 2. Generar código de 6 dígitos aleatorios
                String codigoOTP = String.valueOf((int)(Math.random() * 900000) + 100000);

                // 3. Guardar el token en la base de datos
                otpDAO.guardarToken(usuario.getId(), codigoOTP);

                // 4. Enviar el código al correo del usuario[cite: 1]
                emailService.enviarCodigoOTP(usuario.getEmail(), codigoOTP);

                // 5. Guardar usuario en sesión como "pendiente" y redirigir[cite: 1]
                HttpSession session = request.getSession();
                session.setAttribute("usuarioPendiente", usuario);
                response.sendRedirect("verificar_otp.jsp");

            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Error al procesar el código de seguridad");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        } else {
            // Si las credenciales son incorrectas[cite: 1]
            request.setAttribute("error", "Credenciales incorrectas"); 
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}