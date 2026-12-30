package model;

public class VideojuegoDigital extends Videojuego {
    private double tamanoGB;
    private double descuentoDigital;

    public VideojuegoDigital(int idJuego, int stock, String titulo, String genero, double precioBase, double tamanoGB, double descuentoDigital) {
        super(idJuego, stock, titulo, genero, precioBase);
        this.tamanoGB = tamanoGB;
        this.descuentoDigital = descuentoDigital;
    }

    public VideojuegoDigital(int stock, String titulo, String genero, double precioBase, double tamanoGB, double descuentoDigital) {
        super(stock, titulo, genero, precioBase);
        this.tamanoGB = tamanoGB;
        this.descuentoDigital = descuentoDigital;
    }

    public double getTamanoGB() { 
        return tamanoGB; 
    }
    
    public void setTamanoGB(double tamanoGB) { 
        this.tamanoGB = tamanoGB; }

    public double getDescuentoDigital() { return descuentoDigital; 
    }
    
    public void setDescuentoDigital(double descuentoDigital) { 
        this.descuentoDigital = descuentoDigital; 
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * (1.0 - descuentoDigital);
    }
}
