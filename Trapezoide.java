package Teoricos_9;

public class Trapezoide extends Cuadrilatero {
    public Trapezoide(double x1, double y1, double x2, double y2,
                     double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }
    
    @Override
    public double calcularArea() {
        // Implementación específica para trapezoide
        double base1 = Math.abs(getX2() - getX1());
        double base2 = Math.abs(getX4() - getX3());
        double altura = Math.abs(getY3() - getY1());
        return (base1 + base2) * altura / 2;
    }
}