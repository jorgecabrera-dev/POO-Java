package model;

public class VideojuegoFisico extends Videojuego {
    private double costoEnvio;

    public VideojuegoFisico(int idJuego, int stock, String titulo, String genero, double precioBase, double costoEnvio) {
        super(idJuego, stock, titulo, genero, precioBase);
        this.costoEnvio = costoEnvio;
    }

    public VideojuegoFisico(int stock, String titulo, String genero, double precioBase, double costoEnvio) {
        super(stock, titulo, genero, precioBase);
        this.costoEnvio = costoEnvio;
    }

    public double getCostoEnvio() { 
        return costoEnvio; 
    }
    
    public void setCostoEnvio(double costoEnvio) { 
        this.costoEnvio = costoEnvio; 
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase + costoEnvio;
    }
}
