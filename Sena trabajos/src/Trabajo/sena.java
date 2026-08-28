package Trabajo;
import java.util.Scanner;
public class sena {

	public static void main(String[] args) {
		
		//Primer punto de la parte 2
		Scanner entrada = new Scanner(System.in);
		System.out.println("Escribe un numero:");
		int numero = entrada.nextInt();
		
		if (numero % 2 == 0) {
			System.out.println("El numero " + numero + " es par");
		}else {
			System.out.println("El numero " + numero + " es impar");
		}
		
		
		//Segundo punto parte 2
		System.out.println("\nComo sientes el clima? \n1.Mucho frio \n2.Hace frio \n3.Fresco \n4.Hace calor \n5.Mucho calor ");
		System.out.println("Responde con 1, 2, 3, 4 o 5");
		int numero2 = entrada.nextInt();
		
		//Condicionales
		while (numero2 < 1 || numero2 > 5) {
		    System.out.println("Solo puedes responder con números del 1 al 5.");
		    System.out.print("Intenta nuevamente: ");
		    numero2 = entrada.nextInt();
		}
		if (numero2 == 1) {
		    System.out.println("La temperatura es menor a 0");
		} else if (numero2 == 2) {
		    System.out.println("La temperatura es de 0 a 10");
		} else if (numero2 == 3) {
		    System.out.println("La temperatura es de 10 a 20");
		} else if (numero2 == 4) {
		    System.out.println("La temperatura es de 20 a 30");
		} else {
		    System.out.println("La temperatura es mayor a 30");
		}
		//Tercer punto parte 2
		String nombre = "Maria";
		String nombre2 = "Camilo";
		String nombre3 = "Juan";
		String nombre4 = "Luis";
		
		System.out.println("\nHola "+ nombre + " espero tengas un buen día");
		System.out.println("Hola "+ nombre2 + " espero tengas un buen día");
		System.out.println("Hola "+ nombre3 + " espero tengas un buen día");
		System.out.println("Hola "+ nombre4 + " espero tengas un buen día");
		
		//Cuarto punto parte 2
		 System.out.println("Ingresa un numero positivo:");
		int numero3  = entrada.nextInt();
		
		while (numero3 < 0) {
			System.out.println("Error!! el numero ingresado no es positivo. Intenta Nuevamente!!!");
			numero3 = entrada.nextInt();	
		} 
		if (numero3 > 0 ) {
			System.out.println("Bien hecho el "+ numero3+ " tiene un valor positivo");
		}
	}
}
