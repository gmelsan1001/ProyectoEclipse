package otros;

import java.util.Scanner;

public class esPalindromoSinTildes {

	public static void main(String[] args) {
		System.out.println("Introduce una frase para ver si es un palíndromo");
		Scanner scan = new Scanner(System.in);
		String frase = scan.nextLine();
		scan.close();
		
		String minusculas  = frase.toLowerCase();
		minusculas = minusculas.replace('á', 'a');
		minusculas = minusculas.replace('é', 'e');
		minusculas = minusculas.replace('í', 'i');
		minusculas = minusculas.replace('ó', 'o');
		minusculas = minusculas.replace('ú', 'u');
		minusculas = minusculas.replace('ü', 'u');
		
		String limpia = "";
		for (int i = 0; i < minusculas.length(); i++) {
			char c = minusculas.charAt(i);
			if (Character.isLetter(c)) {
				limpia += c;
			}
		}

		int longitud = limpia.length();
		boolean esPalindromo = true;
		int indice = 0;
		while (esPalindromo && indice < longitud / 2) {
			if (limpia.charAt(indice) != limpia.charAt(longitud - 1 - indice)) {
				esPalindromo = false;
			}
			indice++;
		}
		
		if (esPalindromo) {
			System.out.println("La frase \"" + frase + "\" es un palíndromo");
		} else {
			System.out.println("La frase \"" + frase + "\" no es un palíndromo");
		}
	}

}
