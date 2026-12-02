package otros;

import java.util.Scanner;

import org.apache.commons.lang3.StringUtils;

public class FichaAlumno {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Introduce tu nombre y apellidos: ");
		String nombreOriginal = input.nextLine();
		input.close();

		// lo pasamos todo a minúscula, quitamos los espacios iniciales y finales
		// y creamos un array con las distintas palabras (tolera espacios duplicados)
		String[] nombreArray = nombreOriginal.trim().toLowerCase().split("\\s+");

		// Necesitamos al menos un nombre y dos apellidos
		if (nombreArray.length < 3) {
			System.out.println("Error: introduce al menos un nombre y dos apellidos.");
		} else {
			// a) normalización
			String nombreNormalizado = "";
			for (String cadena : nombreArray) {
				// Ponemos la primera letra en mayúscula de cada parte y agregamos un espacio
				nombreNormalizado += StringUtils.capitalize(cadena) + " ";
			}
			// quitamos el último espacio
			nombreNormalizado = nombreNormalizado.trim();
			System.out.println("a) nombre normalizado. " + nombreNormalizado);

			// b) generación de alias
			String apellido1 = nombreArray[nombreArray.length - 2];
			String apellido2 = nombreArray[nombreArray.length - 1];
			String userNameSinTratar = nombreArray[0].charAt(0) + apellido1
					+ StringUtils.substring(apellido2, 0, 3);
			String userName = StringUtils.replaceChars(userNameSinTratar, "áéíóúü", "aeiouu");
			System.out.println("b) nombre de usuario. " + userName);

			// c) iniciales
			String iniciales = "";
			for (String cadena : nombreArray) {
				// Cogemos la primera letra de cada parte en mayúscula y añadimos un punto
				iniciales += StringUtils.capitalize(cadena).charAt(0) + ".";
			}
			System.out.println("c) iniciales. " + iniciales);
		}
	}
}