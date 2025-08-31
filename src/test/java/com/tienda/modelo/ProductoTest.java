package com.tienda.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Producto.
 */
public class ProductoTest {
    
    @Test
    public void testCrearProductoValido() {
        Producto producto = new Producto("P001", "Laptop", 1200.0, 10);
        
        assertEquals("P001", producto.getId(), "El ID debería ser P001");
        assertEquals("Laptop", producto.getNombre(), "El nombre debería ser Laptop");
        assertEquals(1200.0, producto.getPrecio(), 0.001, "El precio debería ser 1200.0");
        assertEquals(10, producto.getStock(), "El stock debería ser 10");
    }
    
    @Test
    public void testCrearProductoConIdNulo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto(null, "Laptop", 1200.0, 10);
        });
        
        assertTrue(exception.getMessage().contains("ID"), "El mensaje de error debería mencionar el ID");
    }
    
    @Test
    public void testCrearProductoConIdVacio() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("", "Laptop", 1200.0, 10);
        });
        
        assertTrue(exception.getMessage().contains("ID"), "El mensaje de error debería mencionar el ID");
    }
    
    @Test
    public void testCrearProductoConNombreNulo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("P001", null, 1200.0, 10);
        });
        
        assertTrue(exception.getMessage().contains("nombre"), "El mensaje de error debería mencionar el nombre");
    }
    
    @Test
    public void testCrearProductoConNombreVacio() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("P001", "", 1200.0, 10);
        });
        
        assertTrue(exception.getMessage().contains("nombre"), "El mensaje de error debería mencionar el nombre");
    }
    
    @Test
    public void testCrearProductoConPrecioNoPositivo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("P001", "Laptop", 0, 10);
        });
        
        assertTrue(exception.getMessage().contains("precio"), "El mensaje de error debería mencionar el precio");
    }
    
    @Test
    public void testCrearProductoConStockNegativo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("P001", "Laptop", 1200.0, -1);
        });
        
        assertTrue(exception.getMessage().contains("stock"), "El mensaje de error debería mencionar el stock");
    }
    
    @Test
    public void testReducirStock() {
        Producto producto = new Producto("P001", "Laptop", 1200.0, 10);
        producto.reducirStock(3);
        
        assertEquals(7, producto.getStock(), "El stock debería reducirse a 7");
    }
    
    @Test
    public void testReducirStockCantidadNoPositiva() {
        Producto producto = new Producto("P001", "Laptop", 1200.0, 10);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(0);
        });
        
        assertTrue(exception.getMessage().contains("cantidad"), "El mensaje de error debería mencionar la cantidad");
    }
    
    @Test
    public void testReducirStockCantidadMayorQueStock() {
        Producto producto = new Producto("P001", "Laptop", 1200.0, 10);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(11);
        });
        
        assertTrue(exception.getMessage().contains("stock"), "El mensaje de error debería mencionar el stock");
    }
    
    @Test
    public void testEqualsYHashCode() {
        Producto producto1 = new Producto("P001", "Laptop", 1200.0, 10);
        Producto producto2 = new Producto("P001", "Laptop diferente", 999.0, 5);
        Producto producto3 = new Producto("P002", "Laptop", 1200.0, 10);
        
        // Productos con mismo ID deberían ser iguales
        assertEquals(producto1, producto2, "Productos con mismo ID deberían ser iguales");
        assertEquals(producto1.hashCode(), producto2.hashCode(), "Productos iguales deberían tener el mismo hashCode");
        
        // Productos con distinto ID no deberían ser iguales
        assertNotEquals(producto1, producto3, "Productos con distinto ID no deberían ser iguales");
    }
}
