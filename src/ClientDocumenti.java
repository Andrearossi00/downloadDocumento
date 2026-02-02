import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientDocumenti {

    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 5000; // stessa porta del server

        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(5000);

            String nomeDocumento = "reti";
            byte[] sendBuffer = nomeDocumento.getBytes();
            InetAddress address = InetAddress.getByName(hostname);

            DatagramPacket packetToSend = new DatagramPacket(
                    sendBuffer, sendBuffer.length, address, port);
            socket.send(packetToSend);
            System.out.println("Richiesta inviata: " + nomeDocumento);

            byte[] receiveBuffer = new byte[65535];
            DatagramPacket packetReceived = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            socket.receive(packetReceived);

            try (FileOutputStream fos = new FileOutputStream("ricevuto.txt")) {
                fos.write(packetReceived.getData(), 0, packetReceived.getLength());
            }

            System.out.println("Documento ricevuto e salvato come 'ricevuto.txt'");

        } catch (IOException e) {
            System.err.println("Errore o Timeout: " + e.getMessage());
        }
    }
}
