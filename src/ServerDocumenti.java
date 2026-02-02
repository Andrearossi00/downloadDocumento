import java.net.*;
import java.nio.file.Files;
import java.io.File;

public class ServerDocumenti {

    private int porta;
    private DatagramSocket socket;
    private GestoreDocumenti gestoreDocumenti;

    public ServerDocumenti(int porta) throws Exception {
        this.porta = porta;
        socket = new DatagramSocket(porta);
        gestoreDocumenti = new GestoreDocumenti();
    }

    public void avviaServer() throws Exception {
        System.out.println("Server di documenti avviato...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket richiesta =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(richiesta);

            String nomeDocumento =
                    new String(richiesta.getData(), 0, richiesta.getLength());

            Documento doc =
                    gestoreDocumenti.cercaDocumento(nomeDocumento);

            if (doc != null) {
                File file = new File(doc.getPercorsoFile());
                byte[] dati = Files.readAllBytes(file.toPath());

                DatagramPacket risposta =
                        new DatagramPacket(
                                dati,
                                dati.length,
                                richiesta.getAddress(),
                                richiesta.getPort()
                        );

                socket.send(risposta);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        ServerDocumenti server = new ServerDocumenti(5000);
        server.avviaServer();
    }
}
