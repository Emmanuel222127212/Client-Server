package csc2b.server;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

import javax.xml.stream.events.EndDocument;

/**
 * @author 222127212
 * @version 
 */
public class BUKAHandler implements Runnable
{
	
	//attributes
	private Socket clientSocket;
	private PrintWriter pw;
	private BufferedReader is;

	/**
	 * constructor
	 * @param newConnectionToClient pass the client to create streams
	 */
    public BUKAHandler(Socket newConnectionToClient)
    {	
	//Bind streams
    	
    	try {
    		System.out.println("Make the thing");
    		clientSocket = newConnectionToClient;
			pw = new PrintWriter(clientSocket.getOutputStream(),true);	
			is = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			System.out.println(" things made");
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
			
		
    }
    
    /**
     * Run method for the thread
     */
    public void run()
    {
	//Process commands from client
    	boolean Logged = false;
    	boolean running = true;
    	while(running) {
    		try {
    			System.out.println("Waiting...");
				String Request = is.readLine();
				System.out.println("Got Request :" + Request);
				StringTokenizer SplitRequest = new StringTokenizer(Request);
				
				String Command = SplitRequest.nextToken();
				System.out.println("Got Command :" + Command);
				switch (Command) {
				case "AUTH": { //handle the authen tication
					System.out.println("Authorising");
					String Name = SplitRequest.nextToken();
					String Password = SplitRequest.nextToken();
					
					if(matchUser(Name,Password)) {
						Logged = true;
					}
					
					if(Logged) {
						pw.write("200 " + Command + " Successful command You are Lgged in as" + Name+ "\n");
						pw.flush();
						
					}else { pw.write("500 " + Command + " Unsuccessful command " + Name + " is not a user"+ "\n"); 
					pw.flush();}
					
					break;
				} //end of case one
				
				case "LIST":{
					if(Logged) {
						pw.write("200 " + Command + " Successful command Sending List"+ "\n");
						pw.flush();
						pw.write(getFileList().toString()+ "\n");
						pw.flush();
					}else {pw.write("500 " + Command + " Unsuccessful command YOU ARE NOT LOGGED IN"+ "\n");}
					
					break;
				}
				
				case "PDFRET":{
					if(Logged) {
						
						String ID = SplitRequest.nextToken();
						String FileName = idToFile(ID);
						System.out.println(FileName);
						if(FileName!="") {
							pw.write("200 " + Command + " Successful command Sending File"+ "\n");
							pw.flush();
							byte[] buffer = new byte[1024];
							int n =0;
							File sendFile = new File("data/server/"+FileName);
							
							//size
							pw.write((int) sendFile.length()+ "\n");
							pw.flush();
							//name
							
							pw.write(FileName+ "\n");
							pw.flush();
							//file
							FileInputStream fis = new FileInputStream(sendFile);
							DataOutputStream dos = new DataOutputStream(clientSocket.getOutputStream());
							while((n=fis.read(buffer))>0) {
								dos.write(buffer, 0, buffer.length);
								dos.flush();
							}
							
						}else {pw.write("500 " + Command + " Unsuccessful command FILE NOT FOUND"+ "\n");
						pw.flush();}
						
						
					}else {pw.write("500 " + Command + " Unsuccessful command YOU ARE NOT LOGGED IN"+ "\n");
					pw.flush();}
					
					break;
				}
				
				case "LOGOUT":{
					if(Logged) {
						Logged = false;
						running = false;
						pw.write("200 " + Command + " LOGGED OUT"+ "\n");
						pw.flush();
						
					}else {pw.write("500 " + Command + " Unsuccessful command YOU ARE NOT LOGGED IN"+ "\n");
					pw.flush();}
					
					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: " + Command+ "\n");
				}
				//end of switch
				
				//end of try catch
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			
			}
    		
    		
    	}
    }
    
    /**
     * Matches the user information to the information in file retunrs 1 if math found
     * @param username username given
     * @param password password given
     * @return
     */
    private boolean matchUser(String username,String password)
    {
	boolean found = false;
	File userFile = new File("data/server/users.txt"/*OMITTED - Enter file location*/);
	try
	{
		//Code to search users.txt file for match with username and password
	    Scanner scan = new Scanner(userFile);
	    while(scan.hasNextLine()&&!found)
	    {
		String line = scan.nextLine();
		String lineSec[] = line.split("\\s");
		System.out.println(lineSec[0]);
		System.out.println(lineSec[1]);
		System.out.println(username);
		System.out.println(password);
    		
		//***OMITTED - Enter code here to compare user*** 
		if(lineSec[0].equals(username) && lineSec[1].equals(password)) {
			found =true;
			break;
		}
	    }
	    scan.close();
	}
	catch(IOException ex)
	{
	    ex.printStackTrace();
	}
	
	return found;
    }
    
    /**
     * returns list of files server can send for client to download
     * @return
     */
    private ArrayList<String> getFileList()
    {
		ArrayList<String> result = new ArrayList<String>();
		//Code to add list text file contents to the arraylist.
		File lstFile = new File("data/server/PdfList.txt"/*OMITTED - Enter file location*/);
		try
		{
			Scanner scan = new Scanner(lstFile);

			//***OMITTED - Read each line of the file and add to the arraylist***
			while(scan.hasNext()) {
				result.add(scan.nextLine());
				
			}
			
			scan.close();
		}	    
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
		
		return result;
    }
    
    /**
     * Finds file name based on id given
     * @param ID id given
     * @return returns file name
     */
    private String idToFile(String ID)
    {
    	String result = "";
    	//Code to find the file name that matches strID
    	File lstFile = new File("data/server/PdfList.txt"/*OMITTED - Enter file location*/);
    	try
    	{
    		Scanner scan = new Scanner(lstFile);
    		String line = "";
    		//***OMITTED - Read filename from file and search for filename based on ID***
    		while(scan.hasNext()) {
    			line = scan.nextLine();
    			System.out.println(line);
    			StringTokenizer splitline = new StringTokenizer(line);
    			String tempId = splitline.nextToken();
    			
    			System.out.println(tempId);
    			
    			if(tempId.equals(ID) ) {
    				result = splitline.nextToken();
    				break;
    			}
    			
    		}
    		
    		scan.close();
    	}
    	catch(IOException ex)
    	{
    		ex.printStackTrace();
    	}
    	return result;
    }
}
