package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaAlta extends CalculadoraTarifas {
    public int calcularTarifa(Vuelo vuelo, Cliente cliente) {
        vuelo.getRuta().getOrigen();
		int distancia = Aeropuerto.calcularDistancia(vuelo.getRuta().getOrigen(), vuelo.getRuta().getDestino());
        return distancia * 500;
    }

    public String getTemporada() {
        return "Alta";
    }

	@Override
	public int calcularTarifa(Ruta ruta, Cliente cliente) {
		// TODO Auto-generated method stub
		return 0;
	}
}
