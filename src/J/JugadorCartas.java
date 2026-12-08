package J;

import MD.ManoCartas;

import java.util.List;

import MD.Carta;

public abstract class JugadorCartas implements JugarCartas {

	private ManoCartas mano;
	
	public JugadorCartas() {
		mano = new ManoCartas();
	}
	
	public List<Carta> mostrarCartas(){
		return mano.mostrarCartas();
	}
	
	public void elegirCarta(Carta c) {
		mano.elegirCarta(c);
	}
	
	public void ponerCarta(Carta c) {
		mano.ponerCarta(c);
	}
	
	public boolean isVacio() {
		return mano.isVacio();
	}
	
}
