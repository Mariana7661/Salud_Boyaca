package co.sena.cimm.adso.saludboyaca.util;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Este filtro protege todas las páginas dentro de /views/
@WebFilter("/views/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        // Verificamos si el usuario ya completó el login Y el OTP
        boolean logueado = (session != null && session.getAttribute("usuarioLogueado") != null);

        if (logueado) {
            chain.doFilter(request, response); // Deja pasar
        } else {
            // Si no está logueado, lo manda al login con un mensaje
            res.sendRedirect(req.getContextPath() + "/index.jsp?error=access");
        }
    }
}