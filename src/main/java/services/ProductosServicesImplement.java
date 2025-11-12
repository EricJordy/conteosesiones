package services;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Implementación de servicio de productos
 * Devuelve una lista fija de productos
 * Solo cambia el nombre de la clase a ProductosServicesImplement.
 */

import models.Producto;
import java.util.Arrays;
import java.util.List;

public class ProductosServicesImplement implements ProductoServices {

    /*
     * Método listar()
     * Devuelve productos de ejemplo para mostrar en la tabla.
     */
    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, "Computador", "Tecnología", 900.60),
                new Producto(2L, "Mouse", "Tecnología", 15.40),
                new Producto(3L, "Cocina", "Cocina", 80.20),
                new Producto(4L, "Monitor", "Tecnología", 160.00),
                new Producto(5L, "Sofá", "Muebles", 150.60)
        );
    }
}
