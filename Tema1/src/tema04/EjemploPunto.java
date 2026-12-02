package tema04;

import java.util.Scanner;

public class EjemploPunto {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		//Scanner scan = new Scanner(System.in);
		//System.out.println("Escribe la coordenada x");
		//Integer coordenadaX = scan.nextInt();
		//System.out.println("Escribe la coordenada y");
		//Integer coordenadaY = scan.nextInt();
		
		Punto punto1 = new Punto(1, 2);
		punto1.subir(3);
		Punto punto2 = new Punto(1, 3);
		Punto punto3 = punto2.suma(punto1);
		System.out.println(punto3);
		System.out.println(punto3);
	}

}