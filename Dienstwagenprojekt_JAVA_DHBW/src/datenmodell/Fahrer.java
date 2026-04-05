package datenmodell;

public class Fahrer {
    private String fahrerId;
    private String vorname;
    private String nachname;
    private String fuehrerscheinklasse;

    //Setter
    public Fahrer(String fahrerId, String vorname, String nachname, String fuehrerscheinklasse) {
        this.fahrerId=fahrerId.trim();
        this.vorname=vorname.trim();
        this.nachname=nachname.trim();
        this.fuehrerscheinklasse=fuehrerscheinklasse.trim();
    }

    //Getter
    public String getFahrerId() {
        return fahrerId.trim();
    }
    public String getVorname() {
        return vorname.trim();
    }
    public String getNachname() {
        return nachname.trim();
    }
    public String getFuehrerscheinklasse() {
        return fuehrerscheinklasse.trim();
    }

    //Methode, damit ein Fahrer mit allen Details angezeigt wird.
    public String toString() {
        return fahrerId + " " + vorname + " " + nachname + " " + fuehrerscheinklasse;
    }
}
