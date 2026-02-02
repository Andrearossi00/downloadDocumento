import java.util.ArrayList;

public class GestoreDocumenti {

    private ArrayList<Documento> elencoDocumenti;

    public GestoreDocumenti() {
        elencoDocumenti = new ArrayList<>();
        elencoDocumenti.add(
                new Documento("reti", "informatica", "documenti/reti.txt")
        );
    }

    public Documento cercaDocumento(String nomeDocumento) {
        for (Documento d : elencoDocumenti) {
            if (d.getTitolo().equalsIgnoreCase(nomeDocumento)) {
                return d;
            }
        }
        return null;
    }
}

