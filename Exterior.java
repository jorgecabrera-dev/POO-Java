package creacionobjetos;

/**
 *
 * @author pv-alumno
 */
public class Exterior extends Auto {
    
    String color;

    public Exterior() {
    }

    public Exterior(String color) {
        this.color = color;
    }

    public Exterior(String color, String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Exterior: " + "color=" + color
                + "Marca: " + super.marca
                + "Modelo: " + super.modelo
                + "Anio: " + super.anio;
    }
    
    
}
