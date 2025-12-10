package pruebaControlVersiones;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		
		pedirNumero();
		
        System.out.print("Introduce un número entero mayor o igual que 0: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("ERROR: el número debe ser mayor o igual que 0.");
        } else {
            System.out.println("Has introducido el número: " + num);
        }

        System.out.println("RESULTADO - En versiones posteriores se calculará el factorial del número " + num);
        sc.close();
	}
	private static Scanner sc = new Scanner(System.in);

    //TODO: Elimina en la función main la declaración de la variable `sc`, ya que vamos a usar el atributo de la clase.
    //TODO: Haz una llamada adecuada a la función pedirNumero.

	private static int pedirNumero() {
	    System.out.print("Introduce un número entero mayor o igual que 0: ");
	    return sc.nextInt();
	}

}