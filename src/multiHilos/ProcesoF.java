package multiHilos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProcesoF extends Thread {

    @Override
    public void run() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        while (true) {
            LocalDateTime ahora = LocalDateTime.now();
            System.out.println("Fecha y hora: " + ahora.format(formato));
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}