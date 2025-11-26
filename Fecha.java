package Teoricos_8;

public class Fecha {
	private int mes;
	private int dia;
	private int anio;
	
	//Constructor
	public Fecha(int elMes, int elDia, int elAnio) {
		
		mes = comprobarMes(elMes);
		dia = comprobarDia(elDia);
		anio = elAnio;
	
		System.out.printf("Constructor de objeto Fecha para la fecha %s\n", this);
	} 

		
		private int comprobarMes(int mesPrueba)	{
		    if (mesPrueba > 0 && mesPrueba <= 12)  // valida el mes
		        return mesPrueba;
		 else {
		  System.out.printf( "Mes inválido (%d) se estableció en 1.", mesPrueba);
		        return 1;
		}
	}
		
		private int comprobarDia(int diaPrueba)
		{
		    int diasPorMes[] =
		    { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		    // comprueba si el día está dentro del rango para el mes
		    if (diaPrueba > 0 && diaPrueba <= diasPorMes[mes])
		        return diaPrueba;
		    // comprueba si es año bisiesto
		    if (mes == 2 && diaPrueba == 29 && (anio % 400 == 0 ||
		        (anio % 4 == 0 && anio % 100 != 0)))
		        return diaPrueba;
		    System.out.printf("Dia invalido (%d) se establecio en 1.", diaPrueba);
		    return 1; 
		}

		
		public String toString()
		{
		    return String.format("%d/%d/%d", mes, dia, anio);
		}

}
