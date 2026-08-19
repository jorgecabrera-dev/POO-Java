package creacionobjetos;

/**
 *
 * @author pv-alumno
 */
public class PC {
    
    int cantRam;
    String gpu, cpu;

    public PC() {
    }

    public PC(int cantRam, String gpu, String cpu) {
        this.cantRam = cantRam;
        this.gpu = gpu;
        this.cpu = cpu;
    }

    public int getCantRam() {
        return cantRam;
    }

    public void setCantRam(int cantRam) {
        this.cantRam = cantRam;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public String toString() {
        return "PC{" + "cantRam=" + cantRam + ", gpu=" + gpu + ", cpu=" + cpu + '}';
    }
    
    
}
