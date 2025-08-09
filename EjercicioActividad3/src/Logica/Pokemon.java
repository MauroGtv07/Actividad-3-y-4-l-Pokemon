package Logica;


public abstract class Pokemon {
    
    protected int numPokedex;
    protected String nombre;
    protected double peso;
    protected int temporada;
    
    protected abstract void atacarPlacaje ();
    protected abstract void atacarAraniazo ();
    protected abstract void atacarmordisco();
    
}
