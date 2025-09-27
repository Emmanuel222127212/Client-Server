package csc2b.server;

import java.io.IOException;
import java.net.ServerSocket;
/**
 * @author 2221217212
 * @version p06
 * Server class to handle multiple clients
 */
public class Server
{
	
	/**
	 * static main method
	 * @param argv
	 */
    public static void main(String[] argv)
    {
	//Setup server socket and pass on handling of request
    	ServerSocket serverSocket = null;
    	
    	try {
    		System.out.println("making server socket");
			 serverSocket = new ServerSocket(2018);
			 System.out.println("made server socket");
			 
			 while(true) {
 				
 				if(serverSocket!= null) {
 					Thread objThread = new Thread(new BUKAHandler(serverSocket.accept()));
 					System.out.println("Thread made");
         			objThread.start();
         			
 				}else { 
 					System.out.println("NOT MADE");
 				}
 				serverSocket.close();
 				serverSocket = new ServerSocket(2018);}
			 
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    		
    		
    	
    }
}
