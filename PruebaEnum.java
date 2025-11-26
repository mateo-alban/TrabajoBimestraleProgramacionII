package Teoricos_8;

import java.util.EnumSet;

public class PruebaEnum {

	public static void main(String[] args) {
		 System.out.println("Todos los libros:\n");
	        
	        // imprime todos los libros en enum Libro
	        for (Libro libro : Libro.values())
	            System.out.printf("%-10s%-45s%s\n", libro,
	                libro.obtenerTitulo(), libro.obtenerAnioCopyright());
	        
	        System.out.println("\nMostrar un rango de constantes enum:\n");
	        
	        // imprime los primeros cuatro libros
	        for (Libro libro : EnumSet.range(Libro.JHTP6, Libro.CPPHTP4))
	            System.out.printf("%-10s%-45s%s\n", libro,
	                libro.obtenerTitulo(), libro.obtenerAnioCopyright());
	    } // fin de main

	

}
