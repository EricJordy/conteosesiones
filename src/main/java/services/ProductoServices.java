package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Interfaz de servicio de productos
 * Define el contrato para operaciones de productos.
 */

import models.Producto;
import java.util.List;

public interface ProductoServices {
    List<Producto> listar();
}
