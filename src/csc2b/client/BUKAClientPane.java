package csc2b.client;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.StringTokenizer;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * @author 222127212
 * @version p6
 */
public class BUKAClientPane extends VBox
{
	//attributes
	private Socket Client = null;
	private PrintWriter pw;
	private BufferedReader is;
	private Button btnAuth;
	private Button btnList;
	private Button btnLOgOut;
	private Button btnFile;
	private TextArea txtCommandArea;
	private TextArea txtServerResponse;

	/**
	 * sends the command to the server and receives responses
	 * @param Command
	 */
	public void SendCommand(String Command) {
		
		String commandString = Command;
		StringTokenizer splitCommand = new StringTokenizer(commandString);
		String protocolString = splitCommand.nextToken();
		String responseToShowString ="empty";
		System.out.println(protocolString);
		switch (protocolString) {
		case "AUTH": {
			System.out.println("authorising");
			
			try {
				pw.write(commandString + "\n");
				pw.flush();
				System.out.println("Sent");
			responseToShowString =	is.readLine();
			
			System.out.println(responseToShowString);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			break;
		}
		
		case "LIST": {
			try {
				pw.write(commandString + "\n");
				pw.flush();
				String Temp = is.readLine() ;
				if(Temp.startsWith("200")) {
					responseToShowString =	is.readLine();
				} else {responseToShowString = Temp;}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
		}

		case "PDFRET": {
			try {
				System.out.println("Sneding " + commandString);
				pw.write(commandString+ "\n");
				pw.flush();
				
				
				String stResponse = is.readLine();
				StringTokenizer splitRepose = new StringTokenizer(stResponse);
				
				String valueString = splitRepose.nextToken();
				
				if(valueString.equals("200") ) {
					responseToShowString = stResponse;
					//size
					int size = Integer.parseInt(is.readLine());
					//name
					String nameString = is.readLine();
					
					
					//file
					byte[] buffer = new byte[1024];
					File DownFile = new File("data/client/"+nameString);
					FileOutputStream fos = new FileOutputStream(DownFile);
					DataInputStream dis = new DataInputStream(Client.getInputStream());
					
					int n = 0;
					int totalsize = 0;
					
					while(totalsize!=size) {
						
						n = dis.read(buffer, 0, buffer.length);
						 fos.write(buffer, 0, n);
						 totalsize+= n;
					}
					
					fos.close();
					dis.close();
				
				}else {
					responseToShowString =	stResponse;
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
		}
		case "LOGOUT": {
			try {
				pw.write(commandString + "\n");
				pw.flush();
				responseToShowString =	is.readLine();
				Client.close();
				pw.close();
				is.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
		}


		default:
			throw new IllegalArgumentException("Unexpected value: " );
		}
		
		txtServerResponse.setText(responseToShowString);
	}
	
	/**
	 * Constructor
	 */
    public BUKAClientPane()
    {
    	try {
			Client = new Socket("localhost", 2018);
		
			pw = new PrintWriter(Client.getOutputStream(),true);
			is = new BufferedReader(new InputStreamReader(Client.getInputStream()));		
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	new VBox(30);
	//Create client connection
    	//oblcLient = new BUKACLient(2018);
    	
	//Create buttons for each command

    	btnAuth = new Button("Authorize");
    	btnList = new Button("List");
    	btnLOgOut = new Button("LogOut");
    	btnFile = new Button("GetFile");
    	
    	txtCommandArea = new TextArea();
    	txtServerResponse = new TextArea();
	//Use buttons to send commands
    	SetPane();
    	  	
    }
    
    /**
     * sets the button action
     */
    public void SetButtons() {
    	//auth
    	btnAuth.setOnAction(e->{
    		String Commmand = "AUTH " + txtCommandArea.getText();
    		System.out.println(Commmand);
    		SendCommand(Commmand);
    		//oblcLient.SetCommand(Commmand);
    		
    		
    		//System.out.println(oblcLient.GetResponse());
    		
    		//txtServerResponse.setText(oblcLient.GetResponse());
    	
    	});	
    	//list
    	btnList.setOnAction(e->{
    		String Commmand = "LIST";
    		System.out.println(Commmand);
    		SendCommand(Commmand);
    		//oblcLient.SetCommand(Commmand);
    		
    		
    		
    		//System.out.println(oblcLient.GetResponse());
    		
    		//txtServerResponse.setText(oblcLient.GetResponse());
    		
    	});
    	
    	//log
    	btnLOgOut.setOnAction(e->{
    		String Commmand = "LOGOUT";
    		System.out.println(Commmand);
    		SendCommand(Commmand);
    		//oblcLient.SetCommand(Commmand);
    		
    		
    		//System.out.println(oblcLient.GetResponse());
    		//txtServerResponse.setText(oblcLient.GetResponse());
    	});
    	
    	//file
    	btnFile.setOnAction(e->{
    		
    		String Commmand = "PDFRET " + txtCommandArea.getText();
    		System.out.println(Commmand);
    		SendCommand(Commmand);
    		//oblcLient.SetCommand(Commmand);
    		
    		
    		//System.out.println(oblcLient.GetResponse());
    		//txtServerResponse.setText(oblcLient.GetResponse());

    	});
    }
    
    /**
     * serts the pane
     */
    public void SetPane() {
    	SetButtons();
    	getChildren().add(new Label("Command goes in here username or file id"));
    	getChildren().add(txtCommandArea);
    	getChildren().add(txtServerResponse);
    	getChildren().addAll(btnAuth,btnFile,btnList,btnLOgOut);
    }
}
