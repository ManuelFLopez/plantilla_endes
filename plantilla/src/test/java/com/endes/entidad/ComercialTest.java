package com.endes.entidad;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class ComercialTest {
	@Test
	public void testVentas() {
		Comercial comercial = new Comercial("33333333P", "Desiderio", "Durán", 800.0, 2000.0);
		assertEquals(2000.0, comercial.getVentas(), 0.001);
		
		comercial.setVentas(3000.0);
		assertEquals(3000.0, comercial.getVentas(), 0.001);
		
		assertThrows(IllegalArgumentException.class, () -> {
			comercial.setVentas(-100.0);
		});
	}
	
	@Test
	public void setVentas() {
		Comercial comercial = new Comercial("33333333P", "Desiderio", "Durán", 800.0, 2000.0);
		
		
		assertThrows(IllegalArgumentException.class, () -> {
			comercial.setVentas(-100.0);
		});
	}
	@Test
	public void calcularExtra() {
		Comercial comercial = new Comercial("33333333P", "Desiderio", "Durán", 800.0, 2000.0);
		double sueldoEsperado = 800.0 + (2000.0 * 0.10); // Sueldo base + 10% de ventas
		assertEquals(sueldoEsperado, comercial.getSueldo(), 0.001);
		
		comercial.setVentas(3000.0);
		sueldoEsperado = 800.0 + (3000.0 * 0.10);
		assertEquals(sueldoEsperado, comercial.getSueldo(), 0.001);
	}
	@Test
	public void getSueldo() {
		Comercial comercial = new Comercial("33333333P", "Desiderio", "Durán", 800.0, 2000.0);
		double sueldoEsperado = 800.0 + (2000.0 * 0.10); // Sueldo base + 10% de ventas
		assertEquals(sueldoEsperado, comercial.getSueldo(), 0.001);
		
		comercial.setVentas(3000.0);
		sueldoEsperado = 800.0 + (3000.0 * 0.10);
		assertEquals(sueldoEsperado, comercial.getSueldo(), 0.001);
	}
}