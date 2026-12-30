package model;

public abstract class Videojuego implements CalcularPrecio {
    protected int idJuego;
    protected int stock;
    protected String titulo;
    protected String genero;
    protected double precioBase;

    public Videojuego(int idJuego, int stock, String titulo, String genero, double precioBase) {
        this.idJuego = idJuego;
        this.stock = stock;
        this.titulo = titulo;
        this.genero = genero;
        this.precioBase = precioBase;
    }

    public Videojuego(int stock, String titulo, String genero, double precioBase) {
        this.stock = stock;
        this.titulo = titulo;
        this.genero = genero;
        this.precioBase = precioBase;
    }

    public int getIdJuego() { 
        return idJuego; 
    }
    
    public void setIdJuego(int idJuego) { 
        this.idJuego = idJuego; 
    }

    public int getStock() { 
        return stock; 
    }
    
    public void setStock(int stock) { 
        this.stock = stock; 
    }

    public String getTitulo() { 
        return titulo; 
    }
    
    public void setTitulo(String titulo) { 
        this.titulo = titulo; 
    }

    public String getGenero() { 
        return genero; 
    }
    
    public void setGenero(String genero) { 
        this.genero = genero; 
    }

    public double getPrecioBase() { 
        return precioBase; 
    }
    public void setPrecioBase(double precioBase) { 
        this.precioBase = precioBase; 
    }

    @Override 
    public String toString() { 
        return titulo; 
    }

}
