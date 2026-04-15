package test;

import calculadora.Ventana;
import multiHilos.*;

public class TestHilos {
    static void main(String[] args) {
        //Crear hilo desde clase
        ProcesoA pA = new ProcesoA();
        ProcesoB pB = new ProcesoB();
        ProcesoC pC = new ProcesoC(4);
        ProcesoF pF = new  ProcesoF();

        //Crear hilo desde interface
        Thread pD = new Thread(new ProcesoD());
        Thread pE = new Thread(new ProcesoE());

//        pC.dividir(4);
//        pA.imprimir();
//        pB.saludar();
        pF.start();
        pE.start();
        pD.start();
        pC.start();
        pB.start();
        pA.start();
    }
}
