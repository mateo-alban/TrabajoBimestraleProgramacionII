package Teoricos_8;

public class Tiempo2 {
	  private int hora;   
	    private int minuto;  
	    private int segundo; 
	    
	    Tiempo2(){
	    	this(0, 0, 0);
	    }
	 // Constructor
	    
	    public Tiempo2(int h) {
	        this(h, 0, 0); 
	    } 

	    // Constructor de Tiempo2: se suministran hora y minuto, segundo con valor predeterminado de 0
	    public Tiempo2(int h, int m) {
	        this(h, m, 0); 
	    }

	    // Constructor de Tiempo2: se suministran hora, minuto y segundo
	    public Tiempo2(int h, int m, int s) {
	        establecerTiempo(h, m, s); // valida el tiempo
	    } 

	    // Constructor de Tiempo2: se suministra otro objeto Tiempo2
	    public Tiempo2(Tiempo2 tiempo) {
	        
	        this(tiempo.obtenerHora(), tiempo.obtenerMinuto(), tiempo.obtenerSegundo());
	    } 

	    // Métodos "establecer"
	    // establece un nuevo valor de tiempo usando la hora universal; asegura que
	    // los datos sean consistentes, estableciendo los valores inválidos en cero
	    public void establecerTiempo(int h, int m, int s) {
	        establecerHora(h); 
	        establecerMinuto(m); 
	        establecerSegundo(s); 
	    }
	    
	
	    public void establecerHora(int h) {
	        hora = ((h >= 0 && h < 24) ? h : 0);
	    } 

	   
	    public void establecerMinuto(int m) {
	        minuto = ((m >= 0 && m < 60) ? m : 0);
	    }

	    
	    public void establecerSegundo(int s) {
	        segundo = ((s >= 0 && s < 60) ? s : 0);
	    }
	    
	 // obtiene el valor de la hora
	    public int obtenerHora() {
	        return hora;
	    } // fin del método obtenerHora
	    // obtiene el valor del minuto
	    public int obtenerMinuto() {
	        return minuto;
	    } 

	    // obtiene el valor del segundo
	    public int obtenerSegundo() {
	        return segundo;
	    } 

	    // convierte a String en formato de hora universal (HH:MM:SS)
	    public String aStringUniversal() {
	        return String.format(
	        "%02d:%02d:%02d", obtenerHora(), obtenerMinuto(), obtenerSegundo());
	    } 

	    // convierte a String en formato de hora estándar (H:MM:SS AM o PM)
	    public String toString() {
	        return String.format("%d:%02d:%02d %s",
	        ((obtenerHora() == 0 || obtenerHora() == 12) ? 12 : obtenerHora() % 12),
	        obtenerMinuto(), obtenerSegundo(), (obtenerHora() < 12 ? "AM" : "PM"));
	    } 
	    
}
