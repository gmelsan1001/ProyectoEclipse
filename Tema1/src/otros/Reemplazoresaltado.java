package otros;

import java.util.Random;
import java.util.Scanner;

public class Reemplazoresaltado {

	public static void main(String[] args) {
		Random aleatorio = new Random();
		char[] letras = new char[12];

		// 1. Generar 12 letras minúsculas aleatorias
		for (int i = 0; i < letras.length; i++) {
			letras[i] = (char) ('a' + aleatorio.nextInt(26));
		}

		// 2. Mostrar la secuencia original separada por espacios
		System.out.print("Secuencia original: ");
		for (char c : letras) {
			System.out.print(c + " ");
		}
		System.out.println();

		// 3. Pedir una letra
		Scanner input = new Scanner(System.in);
		System.out.print("Escribe una letra: ");
		String entrada = input.nextLine().trim().toLowerCase();
		input.close();

		// 4. Validar que es exactamente una letra a-z
		if (!entrada.matches("[a-z]")) {
			System.out.println("Error: debes escribir una sola letra.");
		} else {
			char buscada = entrada.charAt(0);
			int contador = 0;
			String posiciones = "";

			// 5. Recorrer, contar, anotar posiciones y pasar a mayúscula
			for (int i = 0; i < letras.length; i++) {
				if (letras[i] == buscada) {
					contador++;
					if (!posiciones.isEmpty()) {
						posiciones += ", ";
					}
					posiciones += i;
					letras[i] = Character.toUpperCase(letras[i]);
				}
			}

			// 6. Mostrar la secuencia resultante
			System.out.print("Secuencia resultante: ");
			for (char c : letras) {
				System.out.print(c + " ");
			}
			System.out.println();

			// 7. Mensaje final
			if (contador > 0) {
				System.out.println("Apariciones: " + contador + " en las posiciones [" + posiciones + "]");
			} else {
				System.out.println("La letra '" + buscada + "' no aparece en la secuencia.");
			}
		}
	}
}