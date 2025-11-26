package Teoricos_8;

public enum Libro {
	// declara constantes de tipo enum
	JHTP6("Java How to Program 6e", "2005"),
	CHTP4("C How to Program 4e", "2004"),
	IW3HTP3("Internet & World Wide Web How to Program 3e", "2004"),
	CPPHTP4("C++ How to Program 4e", "2003"),
	VBHTP2("Visual Basic .NET How to Program 2e", "2002"),
	CSHARPHTP1("C# How to Program", "2002");

	// campos de instancia
	private final String titulo; // titulo del libro
	private final String anioCopyright; // año de copyright

	// constructor de enum
	Libro(String tituloLibro, String anio)
	{
	    titulo = tituloLibro;
	    anioCopyright = anio;
	} 

	// método de acceso para el campo titulo
	public String obtenerTitulo()
	{
	    return titulo;
	}

	// método de acceso para el campo anioCopyright
	public String obtenerAnioCopyright()
	{
	    return anioCopyright;
	} 
	 // fin de enum
}
