import java.net.*; import java.io.*;
public class ServeurTCP3 {
    static PrintWriter[] clients = new PrintWriter[7];
    static int count = 0;
    static final int N = 7;
    
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("Serveur en attente de connexion....");
        while(count < N) {
            Socket s = ss.accept();
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            clients[count++] = out;
            new Thread(() -> {
                try {
                    String msg;
                    while((msg = in.readLine()) != null) {
                        for(PrintWriter p : clients) 
                            if(p != null) 
                                p.println(msg);
                    }
                } catch(Exception e) {
                    System.out.println(e.getMessage());
                }
            }).start();
        }
    }
}