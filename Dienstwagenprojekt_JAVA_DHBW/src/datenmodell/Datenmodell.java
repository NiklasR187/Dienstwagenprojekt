package datenmodell;

import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;

/**
 * Die Klasse beinhaltet alle Methoden mit Objekten aus den Klassen Fahrer, Dienstwagen und Fahrten.
 */
public class Datenmodell {

    /**Map, welche die Fahrer nach Fahrer-ID enthält */
    public static Map<String, List<Fahrer>> fahrerMap = new HashMap<>();

    /**Map, welche die Dienstwagen nach Fahrzeug-ID enthält */
    public static Map<String, List<Dienstwagen>> dienstwagenMap = new HashMap<>();

    /**Map, welche die Fahrten nach Fahrer-ID enthält */
    public static Map<String, List<Fahrt>> fahrtMap = new HashMap<>();

    /**
     * Führt den Dateiimport der Datei {@code dienstwagenprojekt2025.db.txt} durch.
     * Durch den Aufruf von {@code readFileToString} wird die Datei eingelesen, die Instanzen gebildet und in die Maps einsortiert.
     */
    public static void dateiImport() {
        readFileToString(new File(".\\dienstwagenprojekt2025.db.txt"));  //Methode "readFileToString" wird mit der dienstwagenProjekt-Datei aufgerufen
    }

    /**
     * Füllt Maps mit den jeweiligen Objekt-IDs
    * @param DB Datei die eingelesen wird
    * @return {@code String data} - Der gesamte Dateiinhalt in einem String
     */
    private static String readFileToString(File DB) {
        String data = "";
        String neueKlasse="";
        try (BufferedReader bf =
                new BufferedReader (
                    new FileReader(DB))) {
            String line = null;
            while ((line=bf.readLine()) !=null) { //Solange die Zeile Daten enthält, wird Inhalt Zeile für Zeile gelesen
                data += line + System.lineSeparator();
                if(line.startsWith("New_Entity")) { //Falls die Zeile mit dem Inhalt "New_Entity" beginnt, wird ermittelt, auf welche Klasse geswitched wird
                    String neuerEintrag="";
                    neuerEintrag = line.split(":")[1].trim();
                    if (neuerEintrag.startsWith("fahrerId,vorname")) {
                         neueKlasse = "Fahrer";
                    }   else if (neuerEintrag.startsWith("fahrzeugId,hersteller")) {
                        neueKlasse = "Dienstwagen";
                    }   else {       
                        neueKlasse ="Fahrt";
                    }
                    continue; //Wichtig, damit der darauffolgende Inhalt weitergelesen wird
                }
            if (!neueKlasse.isEmpty()) { //Wenn bereits feststeht, welche Klasse aktuell ist, sollen die Eigenschaften der Klassenobjekte, welche von einem Komma getrennt sind, als String gespeichert werden
                String[] Eintrag = line.split(",");
                for(int i=0; i<Eintrag.length; i++) {
                    Eintrag[i] = Eintrag[i].trim();
                } //Zu diesem Zeitpunkt wurden die Instanzen noch nicht gebildet, aber die Instanzeigenschaften sind gespeichert
                switch (neueKlasse) { //In diesem switch/case werden je nach Klasse die Instanzen mit den entsprechenden Eigenschaften gebildet.
                    case "Fahrer": //Falls die Klasse "Fahrer" ist, erstelle ein "Fahrer" Objekt, mit FahrerID als Objektname:
                    Fahrer fahrer = new Fahrer(
                    Eintrag[0],
                    Eintrag[1],
                    Eintrag[2],
                    Eintrag[3]
                    );
                    fahrerMap.computeIfAbsent(Eintrag[0], _ -> new ArrayList<>()).add(fahrer); //Falls schon ein Fahrer mit der FahrerID existiert,soll trotzdem ein neuer Fahrer erstellt werden, da Dubletten erlaubt sind
                    break;
                    case "Dienstwagen": //Falls die Klasse "Dienstwagen" ist, erstelle ein "Dienstwagen" Objekt, mit FahrzeugID als Objektname:
                    Dienstwagen dienstwagen = new Dienstwagen(
                    Eintrag[0],
                    Eintrag[1],
                    Eintrag[2],
                    Eintrag[3]
                    );
                    dienstwagenMap.computeIfAbsent(Eintrag[0], _ -> new ArrayList<>()).add(dienstwagen); //Falls schon ein Dienstwagen mit der FahrzeugID existiert,soll trotzdem ein neuer Dienstwagen erstellt werden, da Dubletten erlaubt sind
                    break;
                    case "Fahrt": //Falls die Klasse "Fahrt" ist, erstelle ein "Fahrt" Objekt, mit FahrerID als Objektname:
                    Fahrt fahrt = new Fahrt(
                    Eintrag[0],
                    Eintrag[1],
                    Integer.parseInt(Eintrag[2]),
                    Integer.parseInt(Eintrag[3]),
                    LocalDateTime.parse(Eintrag[4]),
                    LocalDateTime.parse(Eintrag[5])
                    );
                    fahrtMap.computeIfAbsent(Eintrag[0], _ -> new ArrayList<>()).add(fahrt); //Falls schon eine Fahrt mit der FahrerID existiert, soll trotzdem eine neue Fahrt erstellt werden, da Dubletten erlaubt sind
                    break; 
                }   
            }
            }
        }   catch (IOException e) { //Fehlerbehandlung für Probleme beim Lesen der Datei, damit Programm nicht einfach abstürzt
            e.printStackTrace();
            }
        return data; //String, welcher den gesamten Dateiinhalt Zeile für Zeile beinhaltet
    }

    /**
     *Diese Methode ermöglicht die Suche nach Fahrern mittels Vor- oder Nachname und gibt diese mit ihren Details zurück
     * @param fahrerSuche Vor- oder Nachname des Fahrers
     * @return {@code String result} Alle Details zum gescuhten Fahrer
     */
    public static String sucheFahrer(String fahrerSuche) {
        fahrerSuche = fahrerSuche.trim().toLowerCase(); //Gesuchter Fahrername bzw. Teil des Fahrernamens (Vor- oder Nachname)
        String result = "";

        for(List<Fahrer> fahrerListe: fahrerMap.values()) { //Alle Fahrer werden durchgegangen
            for(Fahrer fahrer: fahrerListe) {
                if (fahrer.getNachname().toLowerCase().contains(fahrerSuche) || fahrer.getVorname().toLowerCase().contains(fahrerSuche)) { //Falls Nachnamen oder Vornamen aller Fahrer einen Teil des gesuchten Fahrernamens beinhalten
                    result += fahrer.toString() + "\n"; //Details der gefundenen Fahrer. Fahrer durch Zeilen voneinander getrennt.

                }
            }
        }
        if(!result.isEmpty()) { //Ausgabe der Fahrerdetails, falls vorhanden
            System.out.println(result.trim());
            return result.trim();
        }
        else { //Ausgabe, dass es keinen Fahrer gibt, falls keine gefunden wurden
            System.out.println("Kein Fahrer gefunden");
            return "Kein Fahrer gefunden";
        }
    }

    /**
     *Diese Methode ermöglicht die Suche nach Dienstwagen mittels jeder beliebigen Eigenschaft
     * @param fahrzeugSuche Gesuchte Eigenschaft des Dienstwagens
     * @return {@code String result} Alle Details zum gescuhten Dienstwagen
     */
    public static String fahrzeugSuchen(String fahrzeugSuche) {
        fahrzeugSuche = fahrzeugSuche.trim().toLowerCase(); //Geuschter Dienstwagen (Irgendeine Eigenschaft)
        String result = "";
        for(List<Dienstwagen> dienstwagenListe: dienstwagenMap.values()) { //Alle Dienstwagen werden durchgegangen
            for(Dienstwagen dienstwagen: dienstwagenListe) {
                //Falls irgendeine Dienstwageneigenschaft das gesuchte Wort beinhaltet
                if((dienstwagen.getKennzeichen().toLowerCase().equals(fahrzeugSuche))|| (dienstwagen.getHersteller().toLowerCase().equals(fahrzeugSuche)) || (dienstwagen.getModell().toLowerCase().equals(fahrzeugSuche)) || (dienstwagen.getFahrzeugId().toLowerCase().equals(fahrzeugSuche))) {
                    result += dienstwagen.toString() + "\n"; //Details der gefundenen Dienstwagen. Dienstwagen durch Zeilen voneinander getrennt.
                }
            }
        }
        if(!result.isEmpty()) { //Ausgabe der Dienstwagendetails, falls vorhanden
            System.out.println(result.trim());
            return result.trim();
        }
        else {
            System.out.println("Kein Fahrzeug gefunden"); //Ausgabe, dass es keinen Dienstwagen gibt, falls keine gefunden wurden
            return "Kein Fahrzeug gefunden";
        }
    }

    /**
     *Diese Methode ermöglicht die Suche nach einem Fahrer, welcher mit einem bestimmten Dienstwagen an einem bestimmten Tag geblitzt wurde
     * @param fahrerZeitpunkt Gesuchtes Dienstwagenkennzeichen und Datum
     * @return {@code String result} Vor- und Nachname des geblitzten Fahrers
     */
    public static String fahrzeugBlitzen(String fahrerZeitpunkt) {
        fahrerZeitpunkt = fahrerZeitpunkt.trim(); //Gesuchtes Kennzeichen und gesuchter Fahrerzeitpunkt (durch ";" getrennt )
        String  kennzeichen = fahrerZeitpunkt.split(";")[0].trim(); //Kennzeichen wird gespeichert
        LocalDateTime datum = LocalDateTime.parse(fahrerZeitpunkt.split(";")[1]); //Fahrerzeitpunkt wird gespeichert
        String fahrzeugId ="";
        String result ="";
        for(List<Dienstwagen> dienstwagenListe: dienstwagenMap.values()) { //Alle Dienstwagen werden durchgegangen
            for(Dienstwagen dienstwagen: dienstwagenListe) {
                if(dienstwagen.getKennzeichen().equalsIgnoreCase(kennzeichen)) { //Falls Kennzeichen eines Dienstwagens, dem gesuchten Kennzeichen entspricht, speicher dessen fahrzeugId
                    fahrzeugId = dienstwagen.getFahrzeugId();
                    break;
                }
            }
        }
        List<Fahrt> fahrten = new ArrayList<>();
            for (List<Fahrt> fahrtenListe : fahrtMap.values()) { //Alle Fahrten werden durchgegangen
                for (Fahrt fahrt : fahrtenListe) {
                    if (fahrt.getFahrzeugId().equals(fahrzeugId)) { //Falls die FahrzeugId einer Fahrt, die des gesuchten Dienstwagens entpsricht, dann wird diese Fahrt zur "fahrten" Liste hinzugefügt
                        fahrten.add(fahrt);
                    }
                }
            }
        for(Fahrt fahrt: fahrten) { //Die Liste mit den fahrten des gesuchten dienstwagend wird durchgegangen
            if (!fahrt.getStartZeit().isAfter(datum) && !fahrt.getEndZeit().isBefore(datum)) { //Falls der gesuchte Zeitpunkt zwischen start und endzeit liegt, wird die fahrerId der Fahrt ermittelt
                String fahrerId = fahrt.getFahrerId();
                List<Fahrer> fahrerListe = fahrerMap.getOrDefault(fahrerId, new ArrayList<>()); //Alle Fahrer werden nach denen mit der eben ermittelten fahrerId durchgegangen und die Liste dieser Fahrer wird leer oder gefüllt zurückgegegben
                for(Fahrer fahrer: fahrerListe) { //Die Fahrerliste mit den gesuchten Fahrern wird durchgegangen
                result = fahrer.getVorname() + " " + fahrer.getNachname(); //Vorname und nachname des gesuchten Namens werden gespeichert und schließlich ausgegeben. Falls ein Fahrer gefunden wird, wird diese Methode beendet
                    System.out.println(result);
                    return(result);
                }
            }
        }
            System.out.println("Kein Fahrer gefunden"); //Meldung falls es keinen Fahrer gibt
            return "Kein Fahrer gefunden";
    }

    /**
     *Diese Methode ermöglicht die Suche nach allen Fahrern, die an einem bestimmten Tag mit einem bestimmten Dienstwagen unterwegs waren
     * @param fahrerDatum Fahrer, welche den Dienstwagen fährt und das Datum
     * @return {@code String result} Vor- und Nachname der Fahrer und das Kennzeichen des Dienstwagens
     */
    public static String fahrzeugFahrer(String fahrerDatum) {
        fahrerDatum = fahrerDatum.trim(); //Gesuchter Fahrer und Datum (durch ";" getrennt )
        String gesuchterFahrer = fahrerDatum.split(";")[0]; //Gesuchter Fahrer
        LocalDate gesuchterTag = LocalDate.parse(fahrerDatum.split(";")[1]); //Gesuchtes Datum
        Set<String> ausgabeTeil = new TreeSet<>(); //TreeSet, damit die Ausgabe später alphabetisch sortiert ausgegeben werden kann
        List <Fahrt> fahrtenListe = fahrtMap.getOrDefault(gesuchterFahrer, new ArrayList<>());
        List <String> fahrzeugIdListe = new ArrayList<>();                                                                                                                                 
        for(Fahrt fahrt: fahrtenListe) { //Alle fahrten des gesuchten Fahrers werden durchgegangen
            if (!fahrt.getStartZeit().toLocalDate().isAfter(gesuchterTag) && !fahrt.getEndZeit().toLocalDate().isBefore(gesuchterTag)) { //Falls die Fahrt am gesuchten Tag unternommen wurde
                fahrzeugIdListe.add(fahrt.getFahrzeugId()); //Füge die fahrzeugId dieser Fahrt der "fahrzeugIdListe" hinzu
            }
        }
        for(List <Fahrt> fahrten: fahrtMap.values()) { //Alle fahrten werden durchgegangen
            for(Fahrt fahrt: fahrten) {
                if (!fahrt.getStartZeit().toLocalDate().isAfter(gesuchterTag) && !fahrt.getEndZeit().toLocalDate().isBefore(gesuchterTag)) { //Falls die Fahrt am gesuchten Tag unternommen wurde
                    for(String fahrzeugId: fahrzeugIdListe) { //Gehe die Liste mit den fahrzeugIds durch
                        if(fahrt.getFahrzeugId().equalsIgnoreCase(fahrzeugId)) { //Falls die fahrzeugId der durchgegangenen Fahrt identisch zur fahrzeugId der Fahrt des gesuchten Fahrers ist
                        String gefundeneFahrerId = fahrt.getFahrerId(); //Dann bekomme die FahrerId dieser Fahrt
                        List<Fahrer> fahrerListe = fahrerMap.get(gefundeneFahrerId);
                            for(Fahrer fahrer: fahrerListe) { //Dann gehe diese fahrt, bei der die fahrzeugId identisch ist, durch
                                if(!gesuchterFahrer.equals(fahrer.getFahrerId())) { //Falls der gesuchter Fahrer nicht der ist, der die Fahrt unternommen hat
                                Dienstwagen wagen = dienstwagenMap.get(fahrt.getFahrzeugId()).get(0); //Es wird der erste Dienstwagen mit der fahrzeugId in der Liste genommen, damit keine Dopplungen ausgegeben werden
                                String kennzeichen = wagen.getKennzeichen();
                                String eintrag = fahrer.getVorname() + " " + fahrer.getNachname() + " (" + kennzeichen + ")"; //Dann speicher von diesem Fahrer der diese Fahrt unternommen hat, den Vor- und Nachname, sowie das Kennzeichens des Dienstwagens
                                ausgabeTeil.add(eintrag); //Ausgabeteile werden aneinandergereit
                                }
                            }
                        }
                    }
                }
            }
        }
        if(ausgabeTeil.isEmpty()) { //"Kein Fahrer gefunden" wird ausgegben falls es keinen Fahrer gibt
            System.out.println("Kein Fahrer gefunden");
            return "Keine Fahrer gefunden.";
        } else {
        String endAusgabe = String.join(", ", ausgabeTeil); //Fahrer werden durch Kommas getrennt nacheinander ausgegeben
        System.out.println(endAusgabe);
        return endAusgabe; 
        }
    }
}
/* Es wurden bei jeder Methode System.out.Print verwendet, um im ProjektTester alle Tests zu bestehen. Return wurde für die Unit Tests benötigt, weshalb von beidem Gebrauch gemacht wurde*/



