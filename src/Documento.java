public class Documento {

    private String titolo;
    private String categoria;
    private String percorsoFile;

    public Documento(String titolo, String categoria, String percorsoFile) {
        this.titolo = titolo;
        this.categoria = categoria;
        this.percorsoFile = percorsoFile;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getPercorsoFile() {
        return percorsoFile;
    }
}
