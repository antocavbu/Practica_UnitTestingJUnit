package com.tienda.servicio;

import com.tienda.modelo.Producto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Pruebas unitarias para la clase PedidoService.
 */
public class PedidoServiceTest {
    
    private PedidoService pedidoService;
    private CarritoCompra carrito;
    private Producto producto1;
    private Producto producto2;
    
    @BeforeEach
    public void inicializar() {
        // Se ejecuta antes de cada prueba
        pedidoService = new PedidoService();
        carrito = new CarritoCompra();
        producto1 = new Producto("P001", "Laptop", 1200.0, 10);
        producto2 = new Producto("P002", "Mouse", 25.0, 50);
    }
    
    @AfterEach
    public void limpiar() {
        // Se ejecuta después de cada prueba
        carrito.vaciar();
    }
    
    @Test
    public void testProcesarPedidoExitoso() {
        // Agregar productos al carrito
        carrito.agregarProducto(producto1, 2);
        carrito.agregarProducto(producto2, 3);
        
        // Procesar el pedido
        String pedidoId = pedidoService.procesarPedido(carrito);
        
        // Verificaciones
        assertNotNull(pedidoId, "El ID del pedido no debería ser nulo");
        assertTrue(pedidoId.length() > 0, "El ID del pedido no debería estar vacío");
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío después de procesar el pedido");
        assertEquals(8, producto1.getStock(), "El stock del producto1 debería haberse reducido en 2");
        assertEquals(47, producto2.getStock(), "El stock del producto2 debería haberse reducido en 3");
    }
    
    @Test
    public void testProcesarPedidoCarritoVacio() {
        // Intentar procesar un pedido con carrito vacío
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.procesarPedido(carrito);
        });
        
        assertTrue(exception.getMessage().contains("vacío"), "El mensaje de error debería mencionar que el carrito está vacío");
    }
    
    @Test
    public void testProcesarPedidoCarritoNulo() {
        // Intentar procesar un pedido con carrito nulo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.procesarPedido(null);
        });
        
        assertTrue(exception.getMessage().contains("nulo"), "El mensaje de error debería mencionar que el carrito es nulo");
    }
    
    @Test
    public void testProcesarPedidoSinStockSuficiente() {
        // Agregar producto con cantidad mayor al stock disponible
        carrito.agregarProducto(producto1, 2);
        
        // Reducir stock manualmente para simular que otro proceso consumió el stock
        producto1.reducirStock(9); // Ahora queda 1 de stock
        
        // Intentar procesar el pedido (el carrito tiene 2 unidades pero solo hay 1 en stock)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.procesarPedido(carrito);
        });
        
        assertTrue(exception.getMessage().contains("stock"), "El mensaje de error debería mencionar el stock insuficiente");
    }
    
    @Test
    public void testServicioExternoDisponible() {
        // Verificar la bifurcación de ejecución basada en la disponibilidad del servicio externo
        assumeTrue(pedidoService.isServicioExternoDisponible(), 
                   "Este test se ejecuta solo si el servicio externo está disponible");
        
        // Agregar productos al carrito
        carrito.agregarProducto(producto1, 1);
        
        // Procesar el pedido con servicio externo disponible
        String pedidoId = pedidoService.procesarPedido(carrito);
        
        // Verificaciones
        assertNotNull(pedidoId, "El ID del pedido no debería ser nulo");
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío después de procesar el pedido");
    }
    
    @Test
    public void testServicioExternoNoDisponible() {
        // Configurar servicio externo como no disponible
        pedidoService.setServicioExternoDisponible(false);
        
        // Verificar la bifurcación de ejecución basada en la disponibilidad del servicio externo
        assumeFalse(pedidoService.isServicioExternoDisponible(), 
                    "Este test se ejecuta solo si el servicio externo NO está disponible");
        
        // Agregar productos al carrito
        carrito.agregarProducto(producto1, 1);
        
        // Procesar el pedido con servicio externo no disponible
        String pedidoId = pedidoService.procesarPedido(carrito);
        
        // Verificaciones
        assertNotNull(pedidoId, "El ID del pedido no debería ser nulo aunque el servicio externo no esté disponible");
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío después de procesar el pedido");
    }
    
    @Test
    public void testCancelarPedido() {
        // Crear un mapa de productos para la cancelación
        Map<Producto, Integer> productosDevueltos = new HashMap<>();
        productosDevueltos.put(producto1, 2);
        productosDevueltos.put(producto2, 3);
        
        // Cancelar pedido
        boolean resultado = pedidoService.cancelarPedido("PEDIDO-001", productosDevueltos);
        
        // Verificaciones
        assertTrue(resultado, "El método cancelarPedido debería devolver true");
    }
    
    @Test
    public void testCancelarPedidoIdNulo() {
        // Crear un mapa de productos para la cancelación
        Map<Producto, Integer> productosDevueltos = new HashMap<>();
        productosDevueltos.put(producto1, 2);
        
        // Intentar cancelar pedido con ID nulo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.cancelarPedido(null, productosDevueltos);
        });
        
        assertTrue(exception.getMessage().contains("ID del pedido"), "El mensaje de error debería mencionar el ID del pedido");
    }
    
    @Test
    public void testCancelarPedidoProductosNulos() {
        // Intentar cancelar pedido con mapa de productos nulo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.cancelarPedido("PEDIDO-001", null);
        });
        
        assertTrue(exception.getMessage().contains("productos"), "El mensaje de error debería mencionar los productos");
    }
}
