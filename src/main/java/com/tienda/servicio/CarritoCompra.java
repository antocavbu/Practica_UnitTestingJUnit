package com.tienda.servicio;

import com.tienda.modelo.Producto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Administra la lista de productos seleccionados por el usuario.
 */
public class CarritoCompra {
    private Map<String, Integer> items; // ProductoID -> Cantidad
    private Map<String, Producto> productos; // ProductoID -> Producto
    
    /**
     * Constructor para crear un nuevo carrito de compras.
     */
    public CarritoCompra() {
        this.items = new HashMap<>();
        this.productos = new HashMap<>();
    }
    
    /**
     * Agrega un producto al carrito con la cantidad especificada.
     *
     * @param producto El producto a agregar
     * @param cantidad La cantidad a agregar
     * @return true si se agregó correctamente, false en caso contrario
     */
    public boolean agregarProducto(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        
        if (cantidad > producto.getStock()) {
            return false; // No hay suficiente stock
        }
        
        String productoId = producto.getId();
        productos.put(productoId, producto);
        
        // Si ya existe el producto, aumentamos la cantidad
        if (items.containsKey(productoId)) {
            items.put(productoId, items.get(productoId) + cantidad);
        } else {
            items.put(productoId, cantidad);
        }
        
        return true;
    }
    
    /**
     * Elimina un producto del carrito.
     *
     * @param productoId El ID del producto a eliminar
     * @return true si se eliminó correctamente, false si no existía en el carrito
     */
    public boolean eliminarProducto(String productoId) {
        if (productoId == null || productoId.isEmpty()) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo o vacío");
        }
        
        if (!items.containsKey(productoId)) {
            return false;
        }
        
        items.remove(productoId);
        productos.remove(productoId);
        return true;
    }
    
    /**
     * Cambia la cantidad de un producto en el carrito.
     *
     * @param productoId El ID del producto a modificar
     * @param cantidad La nueva cantidad
     * @return true si se modificó correctamente, false si no existía en el carrito o no hay stock suficiente
     */
    public boolean modificarCantidad(String productoId, int cantidad) {
        if (productoId == null || productoId.isEmpty()) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo o vacío");
        }
        
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        
        if (!items.containsKey(productoId)) {
            return false;
        }
        
        Producto producto = productos.get(productoId);
        if (cantidad > producto.getStock()) {
            return false; // No hay suficiente stock
        }
        
        items.put(productoId, cantidad);
        return true;
    }
    
    /**
     * Obtiene la cantidad de un producto en el carrito.
     *
     * @param productoId El ID del producto
     * @return La cantidad del producto en el carrito, o 0 si no existe
     */
    public int getCantidad(String productoId) {
        return items.getOrDefault(productoId, 0);
    }
    
    /**
     * Calcula el total del carrito.
     *
     * @return El total a pagar
     */
    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            String productoId = entry.getKey();
            Integer cantidad = entry.getValue();
            Producto producto = productos.get(productoId);
            total += producto.getPrecio() * cantidad;
        }
        return total;
    }
    
    /**
     * Vacía el carrito.
     */
    public void vaciar() {
        items.clear();
        productos.clear();
    }
    
    /**
     * Obtiene la lista de productos en el carrito.
     *
     * @return Lista de productos en el carrito
     */
    public List<Producto> getProductos() {
        return new ArrayList<>(productos.values());
    }
    
    /**
     * Verifica si el carrito está vacío.
     *
     * @return true si el carrito está vacío, false en caso contrario
     */
    public boolean estaVacio() {
        return items.isEmpty();
    }
    
    /**
     * Obtiene el número de productos diferentes en el carrito.
     *
     * @return El número de productos diferentes
     */
    public int cantidadProductosDiferentes() {
        return items.size();
    }
}
