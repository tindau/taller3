package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public abstract class CalculadoraTarifas
{
    public abstract int calcularTarifa(Ruta ruta, Cliente cliente);

    protected int calcularDistanciaVuelo(Ruta ruta)
    {
        return ruta.getDistancia();
    }
}
