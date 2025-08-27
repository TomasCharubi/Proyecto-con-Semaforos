package proyectobicicletassemaphore;

import java.util.concurrent.Semaphore;

/**
 *
 * @author tomas
 */
public class Run {

    public static void main(String[] args) {
        Semaphore semaforo_cuadro = new Semaphore(10);
        Semaphore semaforo_manubrio = new Semaphore(10);
        Semaphore semaforo_rueda = new Semaphore(20);
        for(int i=1;i<4;i++){
            Thread hilo=new Thread(new Procesos(semaforo_cuadro,semaforo_manubrio,semaforo_rueda,i));
            hilo.start();
        }
    }
}
