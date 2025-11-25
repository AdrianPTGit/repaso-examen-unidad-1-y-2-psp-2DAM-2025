package Banco;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BancoSinSincronizar {

    public static void main(String[] args) {

        Banco banco = new Banco();

        for (int i = 0; i < 100; i++) {

            Banco.EjecucionTransferencias r =
                    banco.new EjecucionTransferencias(banco, i, 2000);

            Thread t = new Thread(r);
            t.start();
        }
    }
}



class Banco {

    private final double[] cuentas;

    public Banco() {
        cuentas = new double[100];

        for (int i = 0; i < cuentas.length; i++) {
            cuentas[i] = 2000;
        }

        saldoSuficiente=cierreBanco.newCondition();
    }

    class EjecucionTransferencias implements Runnable {

        private Banco banco;
        private double cantidadMaxTranferencia = 2000.00;
        private int cuentaOrigen;

        public EjecucionTransferencias(Banco banco, int cuentaOrigen, double cantidadMaxTranferencia) {
            this.banco = banco;
            this.cantidadMaxTranferencia = cantidadMaxTranferencia;
            this.cuentaOrigen = cuentaOrigen;
        }

        @Override
        public void run() {
            while (true) {

                int cuentaDestino = (int) (Math.random() * 100);
                double cantidad = (int) (Math.random() * cantidadMaxTranferencia);

                try {
                    banco.transferencia(cuentaOrigen, cuentaDestino, cantidad);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                try {
                    int tiempo = (int) (Math.random() * 10);
                    Thread.sleep(tiempo);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public synchronized  void  transferencia(int cuentaorigen, int cuentaDestino, double cantidad) throws InterruptedException {
        //cierreBanco.lock(); // Cuando un hilo entra en bolquea el codigo del metodo, hasta que el hilo ejecuta el codigo
        // por completo.
      //  try{
        while (cuentas[cuentaorigen] < cantidad) {

            //saldoSuficiente.await();
            wait();
        }

        System.out.println(Thread.currentThread());

        cuentas[cuentaorigen] -= cantidad;
        System.out.printf("%10.2f de %d para %d", cantidad, cuentaorigen, cuentaDestino);

        cuentas[cuentaDestino] += cantidad;
        System.out.printf("  Saldo total: %10.2f\n", getsaldoTotal());
       // }finally {
           // cierreBanco.unlock();  // al finalizar la ejecucion del codigo se libera, y permite la entrada de otro nuevo hilo.
       // }
        notifyAll();
    }

    public double getsaldoTotal() {
        double sumaCuentas = 0;

        for (double a : cuentas) {
            sumaCuentas += a;
        }
        return sumaCuentas;
    }

    private Lock cierreBanco = new ReentrantLock();
    private Condition saldoSuficiente;
}
