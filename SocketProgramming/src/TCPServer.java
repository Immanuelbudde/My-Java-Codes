import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class TCPServer {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter IP Address:");
		String ip = obj.nextLine();
		
		System.out.println("Enter Port Number");
		int port = obj.nextInt();
		
		try(ServerSocket ss = new ServerSocket(port);
			Socket socket = ss.accept();
			OutputStream os = socket.getOutputStream();
			InputStream is = socket.getInputStream();
			){
			int data = is.read();
			System.out.println("Data from client: "+data);
			
			int fact = 1;
			for(int i=1; i<=data; i++) {
				fact = fact*i;
			}
				
		}
		catch (IOException e) {
			System.out.println(e);
		}

	}

}
