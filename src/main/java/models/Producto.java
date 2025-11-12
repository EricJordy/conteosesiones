package models;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 11/11/2025  Versión: 1.0
 * Modelo Producto
 * Representar datos de un producto: id, nombre, tipo, precio.
 */

public class Producto {

    /* Atributos encapsulados */
    private Long idProducto;
    private String nombre;
    private String tipo;
    private double precio;

    /* Constructor por defecto */
    public Producto(){}

    /* Constructor completo -con todos los campos */
    public Producto(Long idProducto, String nombre, String tipo, double precio) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    /* Getters y setters para el acceso controlado a atributos */
    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}
