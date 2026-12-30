package model;

public class Venta {
    private int idVenta;
    private Cliente cliente;
    private Videojuego videojuego;
    private double totalPagado;
    private String fecha;

    public Venta(int idVenta, Cliente cliente, Videojuego videojuego, double totalPagado, String fecha) {
        this.idVenta = idVenta;
        this.cliente = cliente;
        this.videojuego = videojuego;
        this.totalPagado = totalPagado;
        this.fecha = fecha;
    }

    public int getIdVenta() { 
        return idVenta; 
    }
    
    public void setIdVenta(int idVenta) { 
        this.idVenta = idVenta; 
    }

    public Cliente getCliente() { 
        return cliente; 
    }
    
    public void setCliente(Cliente cliente) { 
        this.cliente = cliente; 
    }

    public Videojuego getVideojuego() { 
        return videojuego; 
    }
    public void setVideojuego(Videojuego videojuego) { 
        this.videojuego = videojuego; 
    }

    public double getTotalPagado() { 
        return totalPagado; 
    }
    
    public void setTotalPagado(double totalPagado) { 
        this.totalPagado = totalPagado; 
    }

    public String getFecha() { 
        return fecha; 
    }
    
    public void setFecha(String fecha) { 
        this.fecha = fecha; 
    }

}
