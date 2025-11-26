package Teoricos_9;

public class PruebaEmpleadoBaseMasComision {

	public static void main(String[] args) {
		 EmpleadosBaseMasComision empleado = 
		            new EmpleadosBaseMasComision(
		                "Bob", "Lewis", "333-33-3333", 5000, .04, 300);

		        // obtiene datos del empleado por comisión con sueldo base
		        System.out.println(
		            "Informacion del empleado obtenida por metodos establecer: \n");
		        System.out.printf("%s %s\n", "El primer nombre es",
		            empleado.obtenerPrimerNombre());
		        System.out.printf("%s %s\n", "El apellido es",
		            empleado.obtenerApellidoPaterno());
		        System.out.printf("%s %s\n", "El numero de seguro social es",
		            empleado.obtenerNumeroSeguroSocial());
		        System.out.printf("%s %.2f\n", "Las ventas brutas son",
		            empleado.obtenerVentasBrutas());
		        System.out.printf("%s %.2f\n", "La tarifa de comision es",
		            empleado.obtenerTarifaComision());
		        System.out.printf("%s %.2f\n", "El salario base es",
		            empleado.obtenerSalarioBase());

		        empleado.establecerSalarioBase(1000); // establece el salario base

		        System.out.printf("\n%s:\n\n%s\n",
		            "Informacion actualizada del empleado, obtenida por toString",
		            empleado.toString());
	}

}
