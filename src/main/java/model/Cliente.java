package model;

public class Cliente {
    private int idCliente;
    private String nombre;
    private String rut;

    public Cliente(int idCliente, String nombre) {
        this.idCliente = idCliente;
        this.nombre = nombre;
    }

    public Cliente(int idCliente, String nombre, String rut) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.rut = rut;
    }

    public int getIdCliente() { 
        return idCliente; 
    }
    
    public void setIdCliente(int idCliente) { 
        this.idCliente = idCliente; 
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getRut() { 
        return rut; 
    }
    
    public void setRut(String rut) { 
        this.rut = rut; 
    }

    @Override 
    public String toString() { 
        return nombre; 
    }

}
