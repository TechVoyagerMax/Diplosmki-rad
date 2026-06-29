package thread;
import form.MainFormServer;
import util.MyConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;


public class ServerThread extends Thread {
    
    private ServerSocket serverSocket;
    private List<ClientThread> clients;
    private MainFormServer mainForm;
    
    public ServerThread(MainFormServer m) throws IOException{
        Properties prop=new Properties();
        prop.load(new FileInputStream(MyConstants.SERVER_FILE_NAME));
        int port=Integer.parseInt(prop.getProperty(MyConstants.SERVER_PORT));
        serverSocket=new ServerSocket(port);
        clients=new ArrayList<>();
        mainForm=m;
    }
    
    @Override
    public void run(){
        while(!serverSocket.isClosed()){
            System.out.println("Waiting...");
            try{
                Socket socket=serverSocket.accept();
                ClientThread client=new ClientThread(socket,mainForm);
                client.start();
                clients.add(client);
                System.out.println("Client connect!");
            }catch(IOException ex){
                ex.printStackTrace();
            }
        }
        stopClients();
    } 
    private void stopClients(){
        for (ClientThread client : clients) {
            try {
                client.getSocket().close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }} 
    public  void stopServerThread() throws IOException{
        serverSocket.close();
    }
    public ServerSocket getServerSocket() {
        return serverSocket;
    }
}
