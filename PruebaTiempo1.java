package Teoricos_8;

public class PruebaTiempo1 {

	public static void main(String[] args) {
		 Tiempo1 tiempo = new Tiempo1(); // invoca el constructor de Tiempo

		    // imprime representaciones de cadena del tiempo
		    System.out.printf("La hora universal inicial es: ");
		    System.out.println(tiempo.aStringUniversal());
		    System.out.printf("La hora estandar inicial es: ");
		    System.out.println(tiempo.toString());
		    System.out.println(); // imprime una línea en blanco

		    // modifica el tiempo e imprime el tiempo actualizado
		    tiempo.establecerTiempo(13, 27, 6);
		    System.out.printf("La hora universal despues de establecerTiempo es: ");
		    System.out.println(tiempo.aStringUniversal());
		    System.out.printf("La hora estandar despues de establecerTiempo es: ");
		    System.out.println(tiempo.toString());
		    System.out.println(); // imprime una línea en blanco

		    // establece el tiempo con valores inválidos; imprime el tiempo actualizado
		    tiempo.establecerTiempo(99, 99, 99);
		    System.out.println("Despues de intentar ajustes inválidos: ");
		    System.out.printf("Hora universal: ");
		    System.out.println(tiempo.aStringUniversal());
		    System.out.printf("Hora estandar: ");
		    System.out.println(tiempo.toString());
		} // fin de main

	

}
