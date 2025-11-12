package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Implementación de autenticación basada en sesión
 * Obtiene el nombre de usuario desde la sesión HTTP.
 */

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

public class LoginServiceSessionImplement implements LoginService {

    /*
     * Intenta recuperar el atributo "username" de la sesión
     * Devuelve Optional.empty() si no hay usuario logueado.
     */
    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        if (username != null) {
            return Optional.of(username);
        }
        return Optional.empty();
    }
}
