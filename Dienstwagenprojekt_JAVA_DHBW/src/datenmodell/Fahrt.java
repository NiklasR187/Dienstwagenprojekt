package datenmodell;

import java.time.LocalDateTime;

public class Fahrt {
    private String fahrerId;    
    private String fahrzeugId; 
    private int startKm;
    private int endKm;
    private LocalDateTime startZeit; 
    private LocalDateTime endZeit;

    //Setter
    public Fahrt(String fahrerId,String fahrzeugId, int startKm, int endKm, LocalDateTime startZeit, LocalDateTime endZeit) {
        this.fahrerId = fahrerId.trim();
        this.fahrzeugId = fahrzeugId.trim();
        this.startKm = startKm;
        this.endKm = endKm;
        this.startZeit = startZeit;
        this.endZeit = endZeit;
    }

    //Getter
    public int getStartKilometer() {
        return startKm;
    }
    public int getEndKilometer() {
        return endKm;
    }
    public LocalDateTime getStartZeit() {
        return startZeit;
    }
    public LocalDateTime getEndZeit() {
        return endZeit;
    }
    public String getFahrerId() {
        return fahrerId.trim();
    }
    public String getFahrzeugId() {
        return fahrzeugId.trim();
    }

    //Methode, damit eine Fahrt mit allen Details angezeigt wird.
    public String toString() {
    return fahrerId + " " + fahrzeugId + " " + startKm + " " + endKm + " " + startZeit + " " + endZeit;
}
}
