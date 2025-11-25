package ProcessBuilder;

import java.io.IOException;
import java.security.spec.RSAOtherPrimeInfo;

public class Procesos {
    public static void main(String[] args) {

        String so = System.getProperty("os.name");
        String comando;

// Determinar comando Windows o Linux
        if (so.equals("Linux")) {
            System.out.println("linux");
        } else {
            System.out.println("windows");
            ProcessBuilder p1 = new ProcessBuilder("Notepad.exe");
        try {
            p1.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ProcessBuilder p2 = new ProcessBuilder("cmd.exe","/K","dir");
        p2.inheritIO();

        try {
            p2.start();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            Runtime.getRuntime().exec("Notepad.exe");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String [] procesos = {"Notepad.exe", "notas.txt"};

        try {
            Runtime.getRuntime().exec(procesos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

          }
    }
}
