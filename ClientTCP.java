import java.net.*; 
import java.io.*;
public class ClientTCP3 {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 1234);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader sc = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Nom: ");
        String nom = sc.readLine();
        
        new Thread(()->{
            try { 
                String msg; 
                while((msg = in.readLine()) != null) 
                    System.out.println(msg); 
            } catch(Exception e) {}
        }).start();
        //Pour recevoir  et afficher
        while(true) {
            System.out.print("Msg: "); String m = sc.readLine();
            out.println(nom + ": " + m);
        }
    }
}