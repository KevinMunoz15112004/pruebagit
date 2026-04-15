package multiHilos;

public class ProcesoE implements Runnable{

    @Override
    public void run() {
        System.out.println("Kevin Muñoz");
        System.out.println("Nombre:"+Thread.currentThread().getName());
    }
}
