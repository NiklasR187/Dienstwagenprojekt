package tests;

import datenmodell.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class unitTests {

    @BeforeEach
    public void mapsReset() {  //Diese Methode wird vor jedem @Test ausgeführt, damit dieser nicht von Mapinhalten der vorherigen Tests verfälscht wird.
        Datenmodell.fahrerMap.clear();
        Datenmodell.fahrtMap.clear();
        Datenmodell.dienstwagenMap.clear();
    }

    @Test
    public void testsucheFahrer() {
        Fahrer fahrer = new Fahrer("F051", "Andreas", "Hoff", "B");   //Manuelle Objekte werden erstellt
        Fahrer fahrer2 = new Fahrer("F052", "Andreas", "Hoffmann", "BE");
        List<Fahrer> fahrerListe1 = new ArrayList<>(); //Liste für das Objekt wird erstellt
        fahrerListe1.add(fahrer); //Objekt wird der Liste hinzugefügt
        Datenmodell.fahrerMap.put("F051", fahrerListe1); //Liste mit Objekt wird der Map hinzugefügt
        List<Fahrer> fahrerListe2 = new ArrayList<>();
        fahrerListe2.add(fahrer2);
        Datenmodell.fahrerMap.put("F052", fahrerListe2);
        Assertions.assertEquals("F051 Andreas Hoff B\nF052 Andreas Hoffmann BE", Datenmodell.sucheFahrer("Andreas"), "Fahrer wurde nicht ermittelt"); //Methode mit erwarteter Ausgabe wird getetstet
        Assertions.assertEquals("F051 Andreas Hoff B\nF052 Andreas Hoffmann BE", Datenmodell.sucheFahrer("Hoff"), "Fahrer wurde nicht ermittelt");
        /* Dieser Test ermittelt, ob die Methode "sucheFahrer" aus der Klasse "Datenmodell" bei der Suche nach dem Vorname und Nachname beide Fahrerobjekte ausgibt.
        * Dies soll auch passieren, wenn nur Teile des Vor- bzw. Nachnamens gesucht sind */
    }

    @Test
    public void testfahrzeugSuche() {
        Dienstwagen dienstwagen = new Dienstwagen("V026", "Toyota", "Yaris", "S-AZ-1234");
        List <Dienstwagen> dienstwagenListe = new ArrayList<>();
        dienstwagenListe.add(dienstwagen);
        Datenmodell.dienstwagenMap.put("V026", dienstwagenListe);
        Assertions.assertEquals("V026 Toyota Yaris S-AZ-1234", Datenmodell.fahrzeugSuchen("V026"), "Fahrzeug wurde nicht ermittelt" );
        Assertions.assertEquals("V026 Toyota Yaris S-AZ-1234", Datenmodell.fahrzeugSuchen("Toyota"), "Fahrzeug wurde nicht ermittelt" );
        Assertions.assertEquals("V026 Toyota Yaris S-AZ-1234", Datenmodell.fahrzeugSuchen("Yaris"), "Fahrzeug wurde nicht ermittelt" );
        Assertions.assertEquals("V026 Toyota Yaris S-AZ-1234", Datenmodell.fahrzeugSuchen("S-AZ-1234"), "Fahrzeug wurde nicht ermittelt" );
        /* Dieser Test ermittelt, ob die Methode "fahrzeugSuche" durch die Suche jeder Dienstwageneigenschaft den enstrepchenden Dienstwagen ermittelt */
    }

    @Test
    public void testfahrzeugBlitzen() {
        Fahrer fahrer = new Fahrer("F051", "Andreas", "Hoff", "B");
        List<Fahrer> fahrerListe = new ArrayList<>();
        fahrerListe.add(fahrer);
        Datenmodell.fahrerMap.put("F051", fahrerListe);
        Fahrt fahrt = new Fahrt("F051", "V026", 180000, 18075, LocalDateTime.parse("2024-02-14T13:00:00"), LocalDateTime.parse("2024-02-14T14:30:00"));
        List <Fahrt> fahrtListe = new ArrayList<>();
        fahrtListe.add(fahrt);
        Datenmodell.fahrtMap.put("V026", fahrtListe);
        Dienstwagen dienstwagen = new Dienstwagen("V026", "Toyota", "Yaris", "S-AZ-1234");
        List <Dienstwagen> dienstwagenListe = new ArrayList<>();
        dienstwagenListe.add(dienstwagen);
        Datenmodell.dienstwagenMap.put("V026", dienstwagenListe);
        Assertions.assertEquals("Andreas Hoff" , Datenmodell.fahrzeugBlitzen("S-AZ-1234;2024-02-14T13:57:43"), "Fahrer konnte nicht ermittelt werden");
        /* Dieser Test ermittelt, ob die Methode "fahrzeugBlitzen" den entsprechenden Fahrer ermitteln kann, welcher zu einer bestimmten Uhrzeit in einem bestimmten Dienstwagen geblitzt wurde. */
    }

    @Test
    public void testfahrzeugFahrer() {
        Fahrer fahrer = new Fahrer("F051", "Andreas", "Hoff", "B");
        Fahrer fahrer2 = new Fahrer("F052", "Valentin", "Baumann", "BE");
        Fahrer fahrer3 = new Fahrer("F053", "Max", "Mustermann", "B");
        Fahrer fahrer4 = new Fahrer("F054", "Thomas", "Berg", "BE");
        List<Fahrer> fahrerListe = new ArrayList<>();
        fahrerListe.add(fahrer);
        Datenmodell.fahrerMap.put("F051", fahrerListe);
        List<Fahrer> fahrerListe2 = new ArrayList<>();
        fahrerListe2.add(fahrer2);
        Datenmodell.fahrerMap.put("F052", fahrerListe2);
        List<Fahrer> fahrerListe3 = new ArrayList<>();
        fahrerListe3.add(fahrer3);
        Datenmodell.fahrerMap.put("F053", fahrerListe3);
        List<Fahrer> fahrerListe4 = new ArrayList<>();
        fahrerListe4.add(fahrer4);
        Datenmodell.fahrerMap.put("F054", fahrerListe4);
        Fahrt fahrt = new Fahrt("F054", "V026", 190000, 19025, LocalDateTime.parse("2024-02-13T23:45:00"), LocalDateTime.parse("2024-02-14T01:05:00"));
        Fahrt fahrt2 = new Fahrt("F053", "V026", 180000, 18025, LocalDateTime.parse("2024-02-16T13:35:00"), LocalDateTime.parse("2024-02-16T14:30:00"));
        Fahrt fahrt3 = new Fahrt("F052", "V026", 200000, 20175, LocalDateTime.parse("2024-02-14T13:15:00"), LocalDateTime.parse("2024-02-14T14:25:00"));
        Fahrt fahrt4 = new Fahrt("F051", "V026", 180000, 18075, LocalDateTime.parse("2024-02-14T13:10:00"), LocalDateTime.parse("2024-02-14T14:55:00"));
        Fahrt fahrt5 = new Fahrt("F050", "V027", 220000, 22500, LocalDateTime.parse("2024-02-14T15:15:00"), LocalDateTime.parse("2024-02-14T17:25:00"));
        List <Fahrt> fahrtListe = new ArrayList<>();
        fahrtListe.add(fahrt);
        Datenmodell.fahrtMap.put("F054", fahrtListe);
        List <Fahrt> fahrtListe2 = new ArrayList<>();
        fahrtListe2.add(fahrt2);
        Datenmodell.fahrtMap.put("F053", fahrtListe2);
        List <Fahrt> fahrtListe3 = new ArrayList<>();
        fahrtListe3.add(fahrt3);
        Datenmodell.fahrtMap.put("F052", fahrtListe3);
        List <Fahrt> fahrtListe4 = new ArrayList<>();
        fahrtListe4.add(fahrt4);
        Datenmodell.fahrtMap.put("F051", fahrtListe4);
        List <Fahrt> fahrtListe5 = new ArrayList<>();
        fahrtListe5.add(fahrt5);
        Datenmodell.fahrtMap.put("F050", fahrtListe5);
        Dienstwagen dienstwagen = new Dienstwagen("V026", "Toyota", "Yaris", "S-AZ-1234");
        List <Dienstwagen> dienstwagenListe = new ArrayList<>();
        dienstwagenListe.add(dienstwagen);
        Datenmodell.dienstwagenMap.put("V026", dienstwagenListe);
        Assertions.assertEquals("Thomas Berg (S-AZ-1234), Valentin Baumann (S-AZ-1234)", Datenmodell.fahrzeugFahrer("F051;2024-02-14"), "Fahrer konnte nicht ermittelt werden");
        /* Dieser Test ermittelt, ob die Methode "fahrzeugFahrer" alle Fahrer, die an einem bestimmten Tag mit dem selben Dienstwagen wie der gesuchte Fahrer gefahren sind. Hierbei soll der gesuchte Fahrer nicht mit ausgegeben werden */
    }
}
