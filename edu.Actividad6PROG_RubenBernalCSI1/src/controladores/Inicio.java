/***
 * Ruben Bernal Ramos, CSI1
 */

package controladores;

import java.util.Scanner;

/**
 * Clase controladora de la aplicación
 * @author rbr
 * 10/11/2025
 */
public class Inicio {

	/**
	 * Método de entrada de la aplicación
	 * @author rbr
	 * @param args
	 * 10/11/2025
	 */
	public static void main(String[] args) {
		
		//Variable Scanner
		Scanner sc = new Scanner(System.in);

        // Solicitar el número n
        System.out.print("Introduce un número entero: ");
        int n = sc.nextInt();

        // Calcular la altura (n/2). Si es decimal, se trunca automáticamente.
        int altura = n / 2;

        // Dibujar el rectángulo con un método burbuja
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println(); // Salto de línea después de cada fila
        }

        //Cierro la variable Scanner
        sc.close();

	}

}
