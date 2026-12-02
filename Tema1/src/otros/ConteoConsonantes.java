package otros;

import java.util.Scanner;

public class ConteoConsonantes {

	public static void main(String[] args) {
		 System.out.print("Introduce una frase para contar las consonantes: ");
		  Scanner scan = new Scanner(System.in);
		  String frase = scan.nextLine();
		  scan.close();
		  
		  String minusculas = frase.toLowerCase();
		  String patronConsonantes = "[b-df-hj-np-tv-zñ]";
		  
		  int contador = 0;
		  scan.close();
		  //for extendido o foreach	
		  for (char caracter: minusculas.toCharArray()) {
			  String letra = String.valueOf(caracter);
			  if (letra.matches(patronConsonantes)) {
		       contador++;
			  }
		  }
		  System.out.println("La frase \"" + frase + "\" tiene " + contador + " consonantes");
	      }
	}