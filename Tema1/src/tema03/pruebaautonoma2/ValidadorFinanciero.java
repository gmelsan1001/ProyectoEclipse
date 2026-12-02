package tema03.pruebaautonoma2;

import java.util.Scanner;

public class ValidadorFinanciero {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// --- APARTADO A: Validar el código de la factura ---
		System.out.print("Introduce el código de factura: ");
		String codigoFactura = scanner.nextLine();
		if (codigoFactura.matches("[A-Z]{3}-2\\d{3}-\\d{1,6}")) {
			// Verificar formato, en caso positivo seguir, si no terminar programa
			// --- APARTADO B: Validar importe monetario ---
			System.out.print("Introduce el importe monetario: ");
			String importeEntrada = scanner.nextLine();
			scanner.close();

			// Descartar entradas nulas o en blanco y verificar formato
			if (null != importeEntrada && !importeEntrada.isBlank() 
					&& importeEntrada.trim().matches("\\d+([.,]\\d+)?")) {
				// --- APARTADO C: Normalizar el importe solo en caso de ser válido ---
				String importeNormalizado = importeEntrada.trim().replace(',', '.');
				double importe = Double.parseDouble(importeNormalizado);
			// Convertir a numérico y redondear a 2 decimales usando Math.round
			// Formatear asegurando el punto decimal y 2 cifras. Usar el formato %.2f
				System.out.printf("%.2f", importe);
			} else {
				System.out.println("Importe incorrecto!");
			}
			
		} else {
			System.out.println("La factura es incorrecta!");
		}

	}

}