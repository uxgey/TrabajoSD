package Servidor;

import java.util.List;

import MD.Carta;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;

public abstract class JugadorServidorBrisca extends JugadorServidor {
	
	public abstract void enviarCarta(Carta carta);
	public abstract void enviarCartas(List<CartaEspanyolaBrisca> cartas);
	public abstract CartaEspanyolaBrisca recibirCarta();
	public abstract int recibirPuntos();

}
