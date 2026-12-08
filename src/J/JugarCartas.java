package J;

import java.util.List;

import MD.Carta;

public interface JugarCartas {
	
	public List<Carta> mostrarCartas();
	
	public void elegirCarta(Carta c);
	
	public void ponerCarta(Carta c);
	
	public boolean isVacio();

}
