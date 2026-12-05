import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.util.*;

public class CompterMots {

	public static void main(String[] args) throws IOException {
		
		Path cheminVersFichier =  Paths.get("rougeetnoir.txt");
		
		BufferedReader fluxDeLecture = Files.newBufferedReader(cheminVersFichier, Charset.defaultCharset());
		
		Scanner sc = new Scanner(fluxDeLecture);
		
		DictionnaireStringInt dico = new DictionnaireStringInt();
		
		sc.useDelimiter("([^\\p{L}\\p{Nd}]|\\s)+");
		
		while (sc.hasNext()) {
			String motLu = sc.next().toLowerCase();
			dico.ajouterModifier(motLu, dico.rechercherValeur(motLu)+1);
		}
		
		sc.close();
		
		System.out.println(dico);
		
		
	}
}
