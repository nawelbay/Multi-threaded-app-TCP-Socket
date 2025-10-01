
import java.io.*;
import java.net.Socket;

public class Service extends Thread {
    private Socket s;
    private int numClient;

    public Service(Socket sc, int connumber) {
        s = sc;
        numClient = connumber;}
    @Override
    public void run() {

        try {
            OutputStream os = s.getOutputStream();
            PrintWriter pw = new PrintWriter(os, true);
            pw.println("Voues etes client numero" + numClient);
            System.out.println("Connexion du client Num " + numClient);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

