import java.awt.geom.*;       // Para formas geométricas como Ellipse2D
import javax.swing.*;        // Para ventanas y componentes Swing
import java.util.*;          // Para utilizar ArrayList
import java.awt.*;           // Para funciones gráficas
import java.awt.event.*;     // Para manejar eventos como clics en botones

// Clase principal que inicia el programa
public class UsoThreads {

    public static void main(String[] args) {

        // Crear una ventana del tipo MarcoRebote
        JFrame marco = new MarcoRebote();

        // Cuando se cierre la ventana, la aplicación termina
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Hacer visible la ventana
        marco.setVisible(true);


    }
}

class  PellotaHilos implements Runnable{
    private Pelota pelota;
    private Component component;


    //contructor
    public PellotaHilos(Pelota pelota, Component component){
            this.pelota=pelota;
            this.component=component;
    }
    //metodo interfaz Runnable
    @Override
    public void run() {

        System.out.println("Estado del hilo INICIO: "+ Thread.currentThread().isInterrupted());
        // Moverla muchas veces para crear la animación
       // for (int i = 1; i <= 3000; i++) {

        // uso de interrupted()
    //while(!Thread.interrupted()){
        /**
     esto hace que la pelota se mueva indefinidamente, pero ahora al pulsar el boton de detener si se detiene el hilo
     */

        // uso de IsInterrupted
        while(!Thread.currentThread().isInterrupted()){
            // Actualizar la posición
            pelota.mueve_pelota(component.getBounds());

            // Redibujar (no es la forma más moderna, pero funciona)
            component.paint(component.getGraphics());
            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                //System.out.println("Hilo bloqueado, imposible interrumpir, el programa se cerrara");
                // System.exit(0); //cierra el programa
                Thread.currentThread().interrupt();
            }


        }

            // uso de interrupted()


        //}
        System.out.println("Estado del hilo FIN: "+ Thread.currentThread().isInterrupted());
    }
}


// -------------------------------------------------------------
// CLASE Pelota: gestiona la posición y movimiento de la pelota
// -------------------------------------------------------------
class Pelota {

    // Mueve la pelota y cambia la dirección si toca los bordes
    public void mueve_pelota(Rectangle2D limites) {

        // Aumentamos la posición según la velocidad
        x += dx;
        y += dy;

        // Comprobamos el borde izquierdo
        if (x < limites.getMinX()) {
            x = limites.getMinX();
            dx = -dx;  // Invierte la dirección horizontal
        }

        // Comprobamos el borde derecho
        if (x + TAMX >= limites.getMaxX()) {
            x = limites.getMaxX() - TAMX;
            dx = -dx;
        }

        // Comprobamos el borde superior
        if (y < limites.getMinY()) {
            y = limites.getMinY();
            dy = -dy;  // Invierte la dirección vertical
        }

        // Comprobamos el borde inferior
        if (y + TAMY >= limites.getMaxY()) {
            y = limites.getMaxY() - TAMY;
            dy = -dy;
        }
    }

    // Devuelve la forma gráfica de la pelota
    public Ellipse2D getShape() {
        return new Ellipse2D.Double(x, y, TAMX, TAMY);
    }

    // Tamaño constante de la pelota
    private static final int TAMX = 30;
    private static final int TAMY = 30;

    // Posición inicial de la pelota
    private double x = 0;
    private double y = 0;

    // Velocidad inicial de la pelota
    private double dx = 5;
    private double dy = 5;
}




// -------------------------------------------------------------
// CLASE LaminaPelota: panel donde se dibujan las pelotas
// -------------------------------------------------------------
class LaminaPelota extends JPanel {

    // Añade una pelota a la lista de pelotas
    public void add(Pelota b) {
        pelotas.add(b);
    }

    // Dibuja las pelotas en la pantalla
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Dibuja cada pelota almacenada en la lista
        for (Pelota b : pelotas) {
            g2.fill(b.getShape());
        }
    }

    // Lista que almacena todas las pelotas
    private ArrayList<Pelota> pelotas = new ArrayList<Pelota>();
}




// -------------------------------------------------------------
// CLASE MarcoRebote: ventana con la lámina y los botones
// -------------------------------------------------------------
class MarcoRebote extends JFrame {

    public MarcoRebote() {

        // Tamaño y posición de la ventana
        setBounds(600, 300, 800, 350);

        setTitle("Rebotes");

        // Crear la lámina donde se pintan las pelotas
        lamina = new LaminaPelota();
        add(lamina, BorderLayout.CENTER);

        // Panel inferior con botones
        JPanel laminaBotones = new JPanel();


        arranca1 = new JButton("Hilo 1");
        arranca1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                try {
                    comienza_el_juego(evento);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        laminaBotones.add(arranca1);


        arranca2 = new JButton("Hilo 2");
        arranca2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                try {
                    comienza_el_juego(evento);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        laminaBotones.add(arranca2);

        arranca3 = new JButton("Hilo 3");
        arranca3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                try {
                    comienza_el_juego(evento);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        laminaBotones.add(arranca3);

        detener1 = new JButton("detener 1");
        detener1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                detener(evento);
            }
        });

        laminaBotones.add(detener1);

        detener2 = new JButton("Detener 2");
        detener2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                detener(evento);
            }
        });

        laminaBotones.add(detener2);

        detener3 = new JButton("Detener 3");
        detener3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                detener(evento);
            }
        });

        laminaBotones.add(detener3);

        add(laminaBotones, BorderLayout.SOUTH);
    }



    // Añade una nueva pelota y la mueve repetidamente
    public void comienza_el_juego(ActionEvent e) throws InterruptedException {

        // Crear una nueva pelota
        Pelota pelota = new Pelota();

        // Añadirla a la lámina
        lamina.add(pelota);

        Runnable r = new PellotaHilos(pelota, lamina);

        if(e.getSource().equals(arranca1)){
        t1 = new Thread(r);
        t1.start();
    } else if (e.getSource().equals(arranca2)) {
            t2 = new Thread(r);
            t2.start();
        } else if (e.getSource().equals(arranca3)) {
            t3 = new Thread(r);
            t3.start();
        }


    }
    public  void detener(ActionEvent e) {

        if(e.getSource().equals(detener1)){
            t1.interrupt();
        }else if (e.getSource().equals(detener2)) {
            t2.interrupt();
        }else if (e.getSource().equals(detener3)) {
            t3.interrupt();
        }
    }
    private LaminaPelota lamina;     // Panel de dibujo


    Thread t1,t2,t3;

    JButton arranca1, arranca2, arranca3;
    JButton detener1, detener2, detener3;
}
