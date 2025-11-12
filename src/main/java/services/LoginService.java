package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Interfaz de autenticación
 * es un contrato para obtener el nombre de usuario desde la sesion
 */

import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;

public interface LoginService {
    Optional<String> getUsername(HttpServletRequest request);
}
