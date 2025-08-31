package com.tienda;

import com.tienda.modelo.ProductoTest;
import com.tienda.servicio.CarritoCompraTest;
import com.tienda.servicio.PedidoServiceTest;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/**
 * Suite de pruebas que integra todas las pruebas del sistema.
 * En JUnit 5, se utiliza @Suite y @SelectClasses para definir una suite de pruebas.
 */
@Suite
@SelectClasses({
    ProductoTest.class,
    CarritoCompraTest.class,
    PedidoServiceTest.class
})
public class TiendaTestSuite {
    // No es necesario añadir ningún método aquí
}
