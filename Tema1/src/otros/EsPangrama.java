package otros;

import java.util.Scanner;

public class EsPangrama {

	public static void main(String[] args) {
		System.out.println("Introduce una frase para ver si es pangrama");
		Scanner input = new Scanner(System.in);
		String frase = input.nextLine();
		input.close();
		boolean esPangrama = true;
		String minusculas  = frase.toLowerCase();
		minusculas = minusculas.replace('á', 'a');
		minusculas = minusculas.replace('é', 'e');
		minusculas = minusculas.replace('í', 'i');
		minusculas = minusculas.replace('ó', 'o');
		minusculas = minusculas.replace('ú', 'u');
		minusculas = minusculas.replace('ü', 'u');
		
		for (char letra = 'a'; letra <= 'z' && esPangrama; letra++) {
			String letraTexto = String.valueOf(letra);          
		    if (!minusculas.contains(letraTexto)) {
		        esPangrama = false;
		    }
		}
		if (esPangrama) {
			System.out.println("La frase \"" + frase + "\" es un pangrama");
		} else {
			System.out.println("La frase \"" + frase + "\" no es un pangrama");
		}
	}
}
