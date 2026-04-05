package datenmodell;

public class Dienstwagen {
    private String fahrzeugId;
    private String hersteller;
    private String modell;
    private String kennzeichen;

    //Setter
    public Dienstwagen(String id, String hersteller, String modell, String kennzeichen) {
        this.fahrzeugId = id.trim();
        this.hersteller = hersteller.trim();
        this.modell = modell.trim();
        this.kennzeichen = kennzeichen.trim();
    }

    //Getter
    public String getFahrzeugId() {
        return fahrzeugId.trim();
    }
    public String getHersteller() {
        return hersteller.trim();
    }
    public String getModell() {
        return modell.trim();
    }
    public String getKennzeichen() {
        return kennzeichen.trim();
    }

    //Methode, damit ein Dienstwagen mit allen Details angezeigt wird.
    public String toString() {
    return fahrzeugId + " " + hersteller + " " + modell + " " + kennzeichen;
    }
}

