package co.sena.cimm.adso.saludboyaca.servlet;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Random;

import javax.imageio.ImageIO;

import co.sena.cimm.adso.saludboyaca.dao.CitaDAO;
import co.sena.cimm.adso.saludboyaca.dto.Cita;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/consulta-cita")
public class ConsultaCitaServlet extends HttpServlet {
    private CitaDAO citaDAO = new CitaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if ("captcha".equals(accion)) {
            generarCaptcha(request, response);
            return;
        }
        
        request.getRequestDispatcher("/consulta-cita.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String documento = request.getParameter("documento");
        String captchaInput = request.getParameter("captcha");
        HttpSession session = request.getSession();
        String captchaSession = (String) session.getAttribute("captcha");
        
        if (captchaInput != null && captchaInput.equalsIgnoreCase(captchaSession)) {
            List<Cita> citas = citaDAO.buscarCitasPorDocumento(documento, null);
            request.setAttribute("citas", citas);
            session.removeAttribute("captcha");
        } else {
            request.setAttribute("error", "CAPTCHA incorrecto");
        }
        
        request.getRequestDispatcher("/consulta-cita.jsp").forward(request, response);
    }
    
    private void generarCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int width = 160;
        int height = 50;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        
        Random random = new Random();
        g.setColor(new Color(240, 240, 240));
        g.fillRect(0, 0, width, height);
        
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        StringBuilder captchaText = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            captchaText.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        HttpSession session = request.getSession();
        session.setAttribute("captcha", captchaText.toString());
        
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.setColor(new Color(50, 50, 50));
        for (int i = 0; i < captchaText.length(); i++) {
            int x = 20 + i * 22;
            int y = 35 + random.nextInt(10) - 5;
            g.drawString(String.valueOf(captchaText.charAt(i)), x, y);
        }
        
        for (int i = 0; i < 50; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255), 50));
            g.drawLine(random.nextInt(width), random.nextInt(height), random.nextInt(width), random.nextInt(height));
        }
        
        g.dispose();
        response.setContentType("image/png");
        ImageIO.write(image, "png", response.getOutputStream());
    }
}
