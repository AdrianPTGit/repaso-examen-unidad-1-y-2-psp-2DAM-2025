package Sincronizacion_de_hilos;

public class SincronizandoHilos {
    public static void main(String[] args) throws InterruptedException {
        HilosVarios hilo1 = new HilosVarios();
        hilo1.start();

        HilosVarios2 hilo2 = new HilosVarios2(hilo1);
        hilo2.start();

        System.out.println("terminadas las tareas");
    }
}

class  HilosVarios extends Thread{


    public void run(){
        for (int i = 0; i <15 ; i++) {
            System.out.println("Ejecutando hilo: " + i + " " + getName());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class  HilosVarios2 extends Thread{
    private Thread hilo;


    public HilosVarios2(Thread hilo){
        this.hilo=hilo;
    }
    public void run(){

        try {
            hilo.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i = 0; i <15 ; i++) {
            System.out.println("Ejecutando hilo: " + i + " " + getName());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}