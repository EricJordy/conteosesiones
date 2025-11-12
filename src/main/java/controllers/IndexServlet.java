package controllers;
/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Descripción: Servlet de página inicial
 * que muestra contador global de logins y enlaces de navegación
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet({"/index.html", "/index"})
public class IndexServlet extends HttpServlet {

    /*
     * doGet
     * Lee contador global desde el contexto.
     * Imprime HTML minimalista con botones de navegación.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer loginCounter = (Integer) getServletContext().getAttribute("loginCounter");
        if (loginCounter == null) loginCounter = 0;

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Cabeceras Http</title>");
            out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/estilos.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='contenedor-centro tarjeta sombra'>");
            out.println("<h3 class='titulo-seccion centrado'>Manejo de cookies Http</h3>");
            out.println("<div class='user-greeting'>Contador de inicios de sesión: " + loginCounter + "</div>");
            out.println("<ul class='lista-enlaces centrado'>");
            out.println("<li><a class='btn btn-primario' href='productos'>mostrar productos html</a></li>");
            out.println("<li><a class='btn btn-secundario' href='login'>login</a></li>");
            out.println("<li><a class='btn btn-peligro' href='logout'>logout</a></li>");
            out.println("</ul>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
