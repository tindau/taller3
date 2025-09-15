package uniandes.dpoo.aerolinea.tiquetes;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;


public class Tiquete
{
    private String codigo;
    private Vuelo vuelo;
    private Cliente cliente;
    private int tarifa;
    private boolean usado;

    public Tiquete(String codigo, Vuelo vuelo, Cliente cliente, int tarifa)
    {
        this.codigo = codigo;
        this.vuelo = vuelo;
        this.cliente = cliente;
        this.tarifa = tarifa;
        this.usado = false;
    }

    public String getCodigo()
    {
        return this.codigo;
    }

    public Vuelo getVuelo()
    {
        return this.vuelo;
    }

    public Cliente getCliente()
    {
        return this.cliente;
    }

    public int getTarifa()
    {
        return this.tarifa;
    }

    public boolean usado()
    {
        return this.usado;
    }

    public void marcarComoUsado()
    {
        this.usado = true;
    }
}
