package lectureFichier;

import java.io.*;

public class LectureFichier{
    // Version 1: ma méthode lance une/des exceptions mais ne les gère pas
    /*
    public static void main(String[] args) throws FileNotFoundException, IOException {
        File f = new File(args[0]);
        int nbLines=0;
        RandomAccessFile r = new RandomAccessFile(f,"r");
        for (String line=r.readLine() ; line!=null; line=r.readLine()) {
            nbLines++;
        }
        r.close();
        System.out.println(nbLines);
    }
    */

    // Version 2: ma méthode lance des exceptions et les attrape
    public static void main(String[] args) {
        File f;
        int nbLines=0;
        try {
            f = new File(args[0]);
            RandomAccessFile r = new RandomAccessFile(f,"r");
            for (String line=r.readLine() ; line!=null; line=r.readLine()) {
                nbLines++;
            }
            r.close();
        } catch (FileNotFoundException e1) {
            System.err.println("Le fichier "+args[0]+" n'existe pas");
        } catch (IOException e2) {
            System.err.println("Il y a eu une erreur à la lecture du fichier : "
                    +e2.getMessage());
        } catch(ArrayIndexOutOfBoundsException e3){
            System.err.println("Il manque un argument");
        } catch (Exception e4){
            System.err.println("J'attrape une exception que je n'ai oas forcément prévue.");
        }
        System.out.println(nbLines);
    }
}
