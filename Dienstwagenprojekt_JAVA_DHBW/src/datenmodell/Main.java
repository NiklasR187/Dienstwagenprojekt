package datenmodell;

public class Main {
    public static void main(String[] args) {
        Datenmodell.dateiImport(); //Datei wird importiert, eingelesen und Instanzen werden erstellt
        if(args.length ==0) {
            System.out.println("Bitte ein gültiges Argument übergeben"); //Ausgabe um Programmcrash zu vermeiden und eine Anleitung zur Nutzung zu geben, falls es keine Eingabe gibt
            return;
        }

        String eingabe = args[0]; //Speichert die Kommandozeileneingabe in einem String

        if(eingabe.startsWith("--fahrersuche=")) { //Falls Kommandozeileneingabe "--fahrersuche" ist
            String fahrerSuche = eingabe.substring("--fahrersuche=".length()).replace("\"", ""); //"--fahrersuche=" wird ausgeschnitten, damit Methode nur mit gesuchtem Fahrer ausgeführt wird, überflüssige Anführungszeichen werden entfernt
            Datenmodell.sucheFahrer(fahrerSuche); //Durchführung der sucheFahrer-Methode
        }
        else if(eingabe.startsWith("--fahrzeugsuche=")) { //Falls Kommandozeileneingabe "--fahrzeugsuche" ist
            String fahrzeugSuche = eingabe.substring("--fahrzeugsuche=".length()).replace("\"", ""); //"--fahrzeugsuche=" wird ausgeschnitten, damit Methode nur mit gesuchtem Fahrer ausgeführt wird, überflüssige Anführungszeichen werden entfernt
            Datenmodell.fahrzeugSuchen(fahrzeugSuche); //Durchführung der fahrzeugSuchen-Methode
        }
        else if(eingabe.startsWith("--fahrerZeitpunkt=")) { //Falls Kommandozeileneingabe "--fahrerZeitpunkt" ist
            String fahrerZeitpunkt = eingabe.substring("--fahrerZeitpunkt=".length()).replace("\"", ""); //"--fahrerZeitpunkt=" wird ausgeschnitten, damit Methode nur mit gesuchtem Fahrer ausgeführt wird, überflüssige Anführungszeichen werden entfernt
            Datenmodell.fahrzeugBlitzen(fahrerZeitpunkt); //Durchführung der fahrzeugBlitzen-Methode
        }
        else if(eingabe.startsWith("--fahrerDatum=")) { //Falls Kommandozeileneingabe "--fahrerDatum" ist
            String fahrerDatum = eingabe.substring("--fahrerDatum=".length()).replace("\"", ""); //"--fahrerDatum=" wird ausgeschnitten, damit Methode nur mit gesuchtem Fahrer ausgeführt wird, überflüssige Anführungszeichen werden entfernt
            Datenmodell.fahrzeugFahrer(fahrerDatum); //Durchführung der fahrzeugFahrer-Methode
        }
    }
}