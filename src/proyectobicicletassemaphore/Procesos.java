package proyectobicicletassemaphore;

import java.util.concurrent.Semaphore;

/**
 *
 * @author tomas
 */
public class Procesos implements Runnable {

    private Semaphore rueda;
    private Semaphore manubrio;
    private Semaphore cuadro;

    private Semaphore sinc1 = new Semaphore(0);
    private Semaphore sinc2 = new Semaphore(0);
    private Semaphore sinc3 = new Semaphore(0);

    private int indice;

    public Procesos(Semaphore rueda, Semaphore manubrio, Semaphore cuadro, int i) {
        this.rueda = rueda;
        this.manubrio = manubrio;
        this.cuadro = cuadro;
        this.indice = i;
    }

    @Override
    public void run() {
        try {
            procesoOp1();
            sinc1.acquire();
            sinc1.acquire();
            System.out.println("RECOGO RUEDAS!");
            Thread.sleep(2300);
            rueda.release();
            rueda.release();
            procesoOp2();
            sinc2.acquire();
            System.out.println("RECOGO MANUBRIO!");
            Thread.sleep(2300);
            procesoOp3();
            manubrio.release();
            sinc3.acquire();
            System.out.println("RECOGO CUADRO!");
            Thread.sleep(2300);
            cuadro.release();
            System.out.println("BICICLETA "+ indice+ " ARMADA!");
        } catch (Exception e) {
            System.out.println("error.");
        }

    }

    public void procesoOp1() throws InterruptedException {
        rueda.acquire();
        rueda.acquire();
        System.out.println("ENVIA RUEDAS!");
        Thread.sleep(2300);
        sinc1.release();
        sinc1.release();
    }

    public void procesoOp2() throws InterruptedException {
        manubrio.acquire();
        System.out.println("ENVIA MANUBRIO!");
        Thread.sleep(2300);
        sinc2.release();
    }

    public void procesoOp3() throws InterruptedException {
        cuadro.acquire();
        System.out.println("ENVIA CUADRO!");
        Thread.sleep(2300);
        sinc3.release();
    }

}
