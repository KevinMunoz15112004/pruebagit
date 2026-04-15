package test;

import entidades.Factura;

public class TestFactura {
    static void main(String[] args) {
        Factura f = new Factura();
        f.setFecha("2000-9-16");
        f.setMontoConsumo(100);

        Factura f2 = new Factura("A0001", "Juan Perz", "08-08-2000", 5000);
        System.out.println(f);
        System.out.println(f2);
    }
}
