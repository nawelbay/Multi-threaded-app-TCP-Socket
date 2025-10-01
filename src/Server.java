import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {

   int connumber = 0;
   try {
        ServerSocket serverSocket = new ServerSocket(1234);
   while(true) {

           Socket sc = serverSocket.accept();
           connumber++;
           Service service = new Service(sc, connumber);

           service.start();
       }

   } catch (Exception e) {
       e.printStackTrace();
   }

    }
}