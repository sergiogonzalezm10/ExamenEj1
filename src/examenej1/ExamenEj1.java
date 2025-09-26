package examenej1;

import java.util.Scanner;

public class ExamenEj1 {

	public static void main(String[] args) {
		double num1;							//Variable para almacenar número 1
		double num2;							//Variable para almacenar número 2
		double num3;							//Variable para almacenar número 3
		double media;							//Variable para almacenar la media
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Primer número: ");
		num1 = sc.nextDouble();
		System.out.println("Segundo número: ");
		num2 = sc.nextDouble();
		System.out.println("Tercer número: ");
		num3 = sc.nextDouble();
		
		media = ( num1 + num2 + num3 ) / 3;		//Operación para calcular media que luego irá almacenada en la variable
		System.out.println("La media es: " + (double) media);
	}

}
