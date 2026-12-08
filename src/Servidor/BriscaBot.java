package Servidor;

import java.util.List;

import J.JugadorBriscaBot;
import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;

public class BriscaBot extends JugadorServidorBrisca {

	private JugadorBriscaBot jbb;
	private List<CartaEspanyolaBrisca> mesa;

	public BriscaBot() {
		jbb = new JugadorBriscaBot();
		mesa = null;
	}

	@Override
	public void enviarCarta(Carta Brisca) {
		if (Brisca != null) {
			jbb.ponerCarta(Brisca);
		}

	}

	@Override
	public void enviarCartas(List<CartaEspanyolaBrisca> cartas) {
		if (cartas != null) {
			jbb.cartasGanadas(cartas);
		}

	}

	@Override
	public CartaEspanyolaBrisca recibirCarta() {
		return jbb.elegirCarta(mesa);
	}

	@Override
	public int recibirPuntos() {
		return jbb.contarPuntos();
	}

	public void setMesa(List<CartaEspanyolaBrisca> m) {
		mesa = m;
	}
	
	public void triunfo(CartaEspanyolaBrisca c) {
		jbb.setTriunfo(c);
	}
}
