import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class TCPClient {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter IP Address:");
		String ip = obj.nextLine();
		
		System.out.println("Enter Port Number");
		int port = obj.nextInt();
		
		try(Socket socket = new Socket(ip, port);
			OutputStream os = socket.getOutputStream();
			InputStream is = socket.getInputStream();
			){
			os.write(5);
			
			int response = is.read();
			System.out.println("Response from server:"+response);
				
		}
		catch (IOException e) {
			System.out.println(e);
		}

	}

}
