package controllers;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Validar credenciales, crear sesión y mantener contador global.
 * uso de LoginServiceSessionImplement.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginServiceSessionImplement;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    /* Credenciales */
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    /* Contador simple de inicios de sesión */
    private int loginCounter = 0;

    /* Servicio de sesión */
    private final LoginServiceSessionImplement authService = new LoginServiceSessionImplement();

    /*
     * doGet
     * Si ya está logueado, muestra saludo y si no, reenvía a login.jsp.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Optional<String> usernameOptional = authService.getUsername(req);

        if (usernameOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset='utf-8'>");
                out.println("<title>Hola " + usernameOptional.get() + "</title>");
                out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/estilos.css'>");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class='contenedor-centro tarjeta sombra centrado'>");
                out.println("<h1 class='titulo-principal'>Hola " + usernameOptional.get() + " ¡Inicio de sesión exitoso!</h1>");
                out.println("<div class='lista-enlaces centrado'>");
                out.println("<a class='btn btn-secundario' href='" + req.getContextPath() + "/index.html'>Volver</a>");
                out.println("<a class='btn btn-peligro' href='" + req.getContextPath() + "/logout'>Cerrar sesión</a>");
                out.println("</div>");
                out.println("</div>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    /*
     * doPost
     * Valida usuario/clave.
     * En caso de éxito: crea sesión, incrementa contador global y redirige a /productos.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("user");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            // Incrementar contador local
            loginCounter++;

            // Guardar contador en contexto de la app
            getServletContext().setAttribute("loginCounter", loginCounter);

            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Lo sentimos, no está autorizado para ingresar a esta página.");
        }
    }

    /*
     * Util para recuperar contador global desde cualquier request
     */
    public static int getLoginCounter(HttpServletRequest req) {
        Integer counter = (Integer) req.getServletContext().getAttribute("loginCounter");
        return counter != null ? counter : 0;
    }
}
