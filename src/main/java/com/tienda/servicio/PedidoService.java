package com.tienda.servicio;

import com.tienda.modelo.Producto;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Servicio que procesa pedidos realizados por los usuarios.
 */
public class PedidoService {
    
    private boolean servicioExternoDisponible;
    
    public PedidoService() {
        // Por defecto, asumimos que el servicio externo está disponible
        this.servicioExternoDisponible = true;
    }
    
    /**
     * Establece la disponibilidad del servicio externo (para pruebas).
     * 
     * @param disponible true si el servicio externo está disponible
     */
    public void setServicioExternoDisponible(boolean disponible) {
        this.servicioExternoDisponible = disponible;
    }
    
    /**
     * Verifica si el servicio externo está disponible.
     * 
     * @return true si el servicio externo está disponible
     */
    public boolean isServicioExternoDisponible() {
        return servicioExternoDisponible;
    }
    
    /**
     * Procesa un nuevo pedido a partir de un carrito de compra.
     * 
     * @param carrito El carrito de compra con los productos a procesar
     * @return El ID del pedido procesado
     * @throws IllegalArgumentException Si el carrito está vacío o hay productos sin stock
     */
    public String procesarPedido(CarritoCompra carrito) {
        if (carrito == null) {
            throw new IllegalArgumentException("El carrito no puede ser nulo");
        }
        
        if (carrito.estaVacio()) {
            throw new IllegalArgumentException("No se puede procesar un pedido con un carrito vacío");
        }
        
        // Verificar disponibilidad de stock y actualizar inventario
        Map<String, Integer> cantidades = new HashMap<>();
        for (Producto producto : carrito.getProductos()) {
            String productoId = producto.getId();
            int cantidad = carrito.getCantidad(productoId);
            
            if (cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad del producto debe ser mayor que cero");
            }
            
            if (cantidad > producto.getStock()) {
                throw new IllegalArgumentException("No hay suficiente stock para el producto " + producto.getNombre());
            }
            
            cantidades.put(productoId, cantidad);
        }
        
        // Reducir stock
        for (Producto producto : carrito.getProductos()) {
            String productoId = producto.getId();
            int cantidad = cantidades.get(productoId);
            producto.reducirStock(cantidad);
        }
        
        // Generar ID único para el pedido
        String pedidoId = UUID.randomUUID().toString();
        
        // Registrar fecha y hora del pedido
        LocalDateTime fechaHora = LocalDateTime.now();
        
        // Simular envío a servicio externo
        if (!servicioExternoDisponible) {
            // En un caso real, aquí podríamos lanzar una excepción o manejar el error
            // de otra forma
            System.out.println("Advertencia: Servicio externo no disponible, el pedido se procesó localmente");
        }
        
        // Vaciar carrito después de procesar el pedido
        carrito.vaciar();
        
        return pedidoId;
    }
    
    /**
     * Cancela un pedido y restaura el stock.
     * 
     * @param pedidoId El ID del pedido a cancelar
     * @param productos Mapa con los productos y cantidades a restaurar
     * @return true si se canceló correctamente
     */
    public boolean cancelarPedido(String pedidoId, Map<Producto, Integer> productos) {
        if (pedidoId == null || pedidoId.isEmpty()) {
            throw new IllegalArgumentException("El ID del pedido no puede ser nulo o vacío");
        }
        
        if (productos == null || productos.isEmpty()) {
            throw new IllegalArgumentException("La lista de productos no puede ser nula o vacía");
        }
        
        // Simulación de cancelación de pedido
        // En un caso real, aquí verificaríamos que el pedido exista en la base de datos
        
        // Restaurar stock de productos
        for (Map.Entry<Producto, Integer> entry : productos.entrySet()) {
            Producto producto = entry.getKey();
            Integer cantidad = entry.getValue();
            
            // Simulamos la restauración del stock
            // En un caso real, aquí actualizaríamos el stock en la base de datos
        }
        
        return true;
    }
}
