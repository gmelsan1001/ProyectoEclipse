package otros;

import java.util.Arrays;
import java.util.List;

public class CalculadoraNotas {
	
	public static double calcularMedia(List < Integer > notas) {
		
		if(notas == null || notas.isEmpty()) {
			throw new IllegalArgumentException(
				 "La lista de notas no puede estar vacía"
			);
		}
		
		int suma = 0;
		for(int nota: notas) {
			suma += nota;
		}
		
		double media = suma / notas.size();
		return media;
	}
	
	public static void main(String[] args) {
		List < Integer > notas = Arrays.asList(6, 7);
		double resultado = calcularMedia(notas);
		System.out.println("La nota media es: " + resultado);
	}
	
}