-Hauptklassen befinden sich in "./src/datenmodell" und der Projekttester in "./src/" weshalb folgendermaßen kompiliert werden sollte:
-Bitte sicherstellen, dass man sich im Verzeichnis des Projektordners "Dienstwagenprojekt_TINF24C_6843098" befindet
## javac -d out src/datenmodell/*.java src/ProjektTester.java

-Das Testprogramm kann anschließend folgendermaßen gestartet werden:

## java -cp out ProjektTester

-Die .class Dateien landen so im out-Ordner, was für eine aufgeräumte Projektstruktur sorgt

-Unittest Class befindet sich in ./src/tests