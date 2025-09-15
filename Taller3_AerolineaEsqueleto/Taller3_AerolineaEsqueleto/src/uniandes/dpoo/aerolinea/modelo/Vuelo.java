package uniandes.dpoo.aerolinea.modelo;

import java.util.ArrayList;
import java.util.Collection;
import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;

/**
 * Esta clase tiene la información de un vuelo particular que cubre una ruta y se lleva a cabo en una cierta fecha.
 */
public class Vuelo
{
    private String fecha;
    private Ruta ruta;
    private Avion avion;
    private Collection<Tiquete> tiquetes;
    private boolean realizado;

    public Vuelo(String fecha, Ruta ruta, Avion avion)
    {
        this.fecha = fecha;
        this.ruta = ruta;
        this.avion = avion;
        this.tiquetes = new ArrayList<>();
        this.realizado = false;
    }

    public String getFecha()
    {
        return this.fecha;
    }

    public Ruta getRuta()
    {
        return this.ruta;
    }

    public Avion getAvion()
    {
        return this.avion;
    }

    public Collection<Tiquete> getTiquetes()
    {
        return this.tiquetes;
    }

    public boolean realizado()
    {
        return this.realizado;
    }

    public void registrarVueloRealizado()
    {
        this.realizado = true;
        for (Tiquete t : this.tiquetes)
        {
            t.marcarComoUsado();
        }
    }

    public Tiquete venderTiquete(Cliente cliente, CalculadoraTarifas calculadora) throws VueloSobrevendidoException
    {
        if (this.tiquetes.size() >= this.avion.getCapacidad())
        {
            throw new VueloSobrevendidoException("No hay sillas disponibles en el vuelo.");
        }
        int tarifa = calculadora.calcularTarifa(this, cliente);
        String codigo = GeneradorTiquetes.generarCodigo();
        Tiquete tiquete = new Tiquete(codigo, this, cliente, tarifa);
        this.tiquetes.add(tiquete);
        return tiquete;
    }
}
