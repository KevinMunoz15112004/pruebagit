package multiHilos;

import calculadora.Ventana;

public class ProcesoD implements Runnable{

    @Override
    public void run() {
        Ventana.launch(Ventana.class);
    }
}
