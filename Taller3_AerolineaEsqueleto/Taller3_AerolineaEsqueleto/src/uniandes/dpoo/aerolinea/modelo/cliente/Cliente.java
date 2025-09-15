package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.Collection;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;


public abstract class Cliente
{
    protected String identificador;
    protected String nombre;
    protected Collection<Tiquete> tiquetes;

    public Cliente(String identificador, String nombre)
    {
        this.identificador = identificador;
        this.nombre = nombre;
        this.tiquetes = new ArrayList<>();
    }

    public String getIdentificador()
    {
        return this.identificador;
    }

    public String getNombre()
    {
        return this.nombre;
    }

    public void agregarTiquete(Tiquete t)
    {
        this.tiquetes.add(t);
    }

    public Collection<Tiquete> getTiquetes()
    {
        return this.tiquetes;
    }
}
