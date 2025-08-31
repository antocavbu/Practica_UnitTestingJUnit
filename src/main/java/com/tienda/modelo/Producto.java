package com.tienda.modelo;

/**
 * Representa un artículo disponible en la tienda.
 */
public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private int stock;

    /**
     * Constructor para crear un nuevo producto.
     *
     * @param id Identificador único del producto
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     * @param stock Cantidad disponible en inventario
     */
    public Producto(String id, String nombre, double precio, int stock) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo o vacío");
        }
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacío");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
    
    public void reducirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay suficiente stock disponible");
        }
        
        this.stock -= cantidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return id.equals(producto.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
