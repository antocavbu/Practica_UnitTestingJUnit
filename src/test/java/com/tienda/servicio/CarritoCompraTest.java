package com.tienda.servicio;

import com.tienda.modelo.Producto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase CarritoCompra.
 */
public class CarritoCompraTest {
    
    private CarritoCompra carrito;
    private Producto producto1;
    private Producto producto2;
    
    @BeforeEach
    public void inicializar() {
        // Se ejecuta antes de cada prueba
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
    public void testAgregarProducto() {
        // Probar agregar un producto con cantidad válida
        boolean resultado = carrito.agregarProducto(producto1, 2);
        
        assertTrue(resultado, "Debería devolver true al agregar un producto con stock suficiente");
        assertEquals(2, carrito.getCantidad("P001"), "La cantidad del producto en el carrito debería ser 2");
        assertEquals(1, carrito.cantidadProductosDiferentes(), "Debería haber 1 producto diferente en el carrito");
    }
    
    @Test
    public void testAgregarProductoSinStock() {
        // Probar agregar un producto con cantidad mayor al stock disponible
        boolean resultado = carrito.agregarProducto(producto1, 15); // Stock es 10
        
        assertFalse(resultado, "Debería devolver false al intentar agregar más unidades que el stock disponible");
        assertEquals(0, carrito.getCantidad("P001"), "No debería haberse agregado el producto al carrito");
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío");
    }
    
    @Test
    public void testAgregarProductoCantidadInvalida() {
        // Probar agregar un producto con cantidad inválida
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            carrito.agregarProducto(producto1, 0);
        });
        
        assertTrue(exception.getMessage().contains("cantidad"), "El mensaje de error debería mencionar la cantidad");
    }
    
    @Test
    public void testAgregarProductoNulo() {
        // Probar agregar un producto nulo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            carrito.agregarProducto(null, 1);
        });
        
        assertTrue(exception.getMessage().contains("producto"), "El mensaje de error debería mencionar el producto");
    }
    
    @Test
    public void testEliminarProducto() {
        // Agregar y luego eliminar un producto
        carrito.agregarProducto(producto1, 2);
        boolean resultado = carrito.eliminarProducto("P001");
        
        assertTrue(resultado, "Debería devolver true al eliminar un producto existente");
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío después de eliminar el producto");
    }
    
    @Test
    public void testEliminarProductoInexistente() {
        // Intentar eliminar un producto que no está en el carrito
        boolean resultado = carrito.eliminarProducto("P999");
        
        assertFalse(resultado, "Debería devolver false al intentar eliminar un producto inexistente");
    }
    
    @Test
    public void testModificarCantidad() {
        // Agregar producto y luego modificar su cantidad
        carrito.agregarProducto(producto1, 2);
        boolean resultado = carrito.modificarCantidad("P001", 5);
        
        assertTrue(resultado, "Debería devolver true al modificar la cantidad correctamente");
        assertEquals(5, carrito.getCantidad("P001"), "La cantidad del producto debería haberse actualizado a 5");
    }
    
    @Test
    public void testModificarCantidadExcediendoStock() {
        // Agregar producto y luego intentar modificar su cantidad excediendo el stock
        carrito.agregarProducto(producto1, 2);
        boolean resultado = carrito.modificarCantidad("P001", 15); // Stock es 10
        
        assertFalse(resultado, "Debería devolver false al intentar modificar a una cantidad que excede el stock");
        assertEquals(2, carrito.getCantidad("P001"), "La cantidad del producto no debería haberse modificado");
    }
    
    @Test
    public void testCalcularTotal() {
        // Agregar múltiples productos y calcular el total
        carrito.agregarProducto(producto1, 2); // 2 * 1200 = 2400
        carrito.agregarProducto(producto2, 3); // 3 * 25 = 75
        
        double total = carrito.calcularTotal();
        
        assertEquals(2475.0, total, 0.001, "El total calculado debería ser 2475.0");
    }
    
    @Test
    public void testVaciarCarrito() {
        // Agregar productos y luego vaciar el carrito
        carrito.agregarProducto(producto1, 2);
        carrito.agregarProducto(producto2, 3);
        
        assertFalse(carrito.estaVacio(), "El carrito no debería estar vacío después de agregar productos");
        
        carrito.vaciar();
        
        assertTrue(carrito.estaVacio(), "El carrito debería estar vacío después de vaciarlo");
        assertEquals(0, carrito.calcularTotal(), 0.001, "El total debería ser 0 después de vaciar el carrito");
    }
}
