package creacionobjetos;

/**
 *
 * @author pv-alumno
 */
public class SUV extends Auto {
    
    int capMaleta;

    public SUV() {
    }

    public SUV(int capMaleta) {
        this.capMaleta = capMaleta;
    }

    public SUV(int capMaleta, String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.capMaleta = capMaleta;
    }

    public int getCapMaleta() {
        return capMaleta;
    }

    public void setCapMaleta(int capMaleta) {
        this.capMaleta = capMaleta;
    }

    @Override
    public String toString() {
//        return super.toString() + "SUV{" + "capMaleta=" + capMaleta + '}';
        return "SUV: " + "capMaleta=" + capMaleta 
                + "Marca: " + super.marca
                + "Modelo: " + super.modelo
                + "Anio: " + super.anio;
    }
    
    
    
}
