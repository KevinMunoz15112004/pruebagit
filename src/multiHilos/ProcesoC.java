package multiHilos;

public class ProcesoC extends Thread {
    private int n;

    public ProcesoC(int n) {
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 100; i > -2; i--) {
            System.out.println(n / i);
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
