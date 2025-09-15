package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {
    public int calcularTarifa(Vuelo vuelo, Cliente cliente) {
        vuelo.getRuta().getOrigen();
		int distancia = Aeropuerto.calcularDistancia(vuelo.getRuta().getOrigen(), vuelo.getRuta().getDestino());
        return distancia * 300;
    }

    public String getTemporada() {
        return "Baja";
    }

	@Override
	public int calcularTarifa(Ruta ruta, Cliente cliente) {
		// TODO Auto-generated method stub
		return 0;
	}
}
