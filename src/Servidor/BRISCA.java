package Servidor;

import java.util.LinkedList;
import java.util.List;

import MD.Baraja;
import MD.CartaEspanyola;
import MD.CartaEspanyolaBrisca;
import MD.PaloEspanyola;
import MD.ValorEspanyola;

public class BRISCA {

	private Baraja cartas;
	private CartaEspanyolaBrisca triunfo;
	private List<CartaEspanyolaBrisca> mesa;
	private List<JugadorServidor> j;
	private int turno;

	public BRISCA(List<JugadorServidor> juega) {
		j = juega;
		turno = 0;
		try {

			cartas = crearBaraja();
			cartas.barajar();

			for (int i = 0; i < 3; i++) {
				enviarCartas();
			}
			triunfo = (CartaEspanyolaBrisca) cartas.sacarCarta();
			for (JugadorServidor jug : juega) {
				if (jug instanceof BriscaBot bb) {
					bb.triunfo(triunfo);
				} else {
					((JugadorServidorBrisca) jug).enviarCarta(triunfo);
				}
			}

			while (!conexionesCerradas() && !cartas.isVacio()) {
				mesa = recibirCartas();
				if (conexionesCerradas()) {
					break;
				}
				turno = determinarGanador(mesa);
				for (int i = 0; i < j.size(); i++) {
					((JugadorServidorBrisca) j.get(i)).enviarCartas(i == turno ? mesa : null);
					if (!cartas.isVacio()) {
						((JugadorServidorBrisca) j.get(i)).enviarCarta((CartaEspanyolaBrisca) cartas.sacarCarta());
					} else {
						((JugadorServidorBrisca) j.get(i)).enviarCarta(triunfo);
					}
				}
			}

			if (!conexionesCerradas()) {
				for (int i = 0; i < 3; i++) {
					if (conexionesCerradas()) {
						break;
					}
					mesa = recibirCartas();
					turno = determinarGanador(mesa);
					for (int c = 0; c < j.size(); c++) {
						((JugadorServidorBrisca) j.get(c)).enviarCartas(c == turno ? mesa : null);
						if (i == 0) {
							((JugadorServidorBrisca) j.get(c)).enviarCarta(null);
						}
					}
				}

				if (conexionesCerradas()) {
					turno = getPuntos();
					for (int i = 0; i < j.size(); i++) {
						if (((JugadorServidorBrisca) j.get(i)) instanceof JuegaServ jug) {
							jug.enviarGanador(i == turno);
						}
					}
				}

			}
		} finally {
			cerrarConexiones();
		}
	}

	private boolean conexionesCerradas() {
		for (JugadorServidor s : j) {
			if (s != null && s instanceof JuegaServ js && js.conexionCerrada()) {
				return true;
			}
		}
		return false;
	}

	private void cerrarConexiones() {
		for (JugadorServidor s : j) {
			if (s != null && s instanceof JuegaServ js && !js.conexionCerrada()) {
				js.cerrar();
			}
		}
	}

	private Baraja crearBaraja() {
		Baraja bar = new Baraja();
		for (PaloEspanyola p : PaloEspanyola.values()) {
			for (ValorEspanyola v : ValorEspanyola.values()) {
				bar.ponerCarta(new CartaEspanyolaBrisca(v, p));
			}
		}
		return bar;
	}

	private void enviarCartas() {
		for (int i = turno; i < j.size(); i++) {
			((JugadorServidorBrisca) j.get(i)).enviarCarta(cartas.sacarCarta());
		}
		for (int i = 0; i < turno; i++) {
			((JugadorServidorBrisca) j.get(i)).enviarCarta(cartas.sacarCarta());
		}
	}

	private List<CartaEspanyolaBrisca> recibirCartas() {
		List<CartaEspanyolaBrisca> lista = new LinkedList<>();
		for (int i = turno; i < j.size(); i++) {
			if (j.get(i) instanceof BriscaBot bb) {
				bb.setMesa(lista);
			} else {
				((JugadorServidorBrisca) j.get(i)).enviarCartas(lista);
			}
			lista.add(((JugadorServidorBrisca) j.get(i)).recibirCarta());
		}
		for (int i = 0; i < turno; i++) {
			if (j.get(i) instanceof BriscaBot bb) {
				bb.setMesa(lista);
			} else {
				((JugadorServidorBrisca) j.get(i)).enviarCartas(lista);
			}
			lista.add(((JugadorServidorBrisca) j.get(i)).recibirCarta());
		}
		return lista;
	}

	private int determinarGanador(List<CartaEspanyolaBrisca> bd) {
		int i = 0;
		if (bd != null && !bd.isEmpty()) {
			CartaEspanyolaBrisca br = bd.getFirst();
			for (CartaEspanyolaBrisca ca : bd) {
				if (ca != null && ca.mismoPalo(triunfo)) {
					if (ca.mismoPalo((CartaEspanyola) br)) {
						br = br.maiorValor(ca) ? br : ca;
					} else {
						br = ca;
					}
				} else if (ca != null && ca.mismoPalo(br)) {
					br = br.maiorValor(ca) ? br : ca;
				}
			}
			return (turno + bd.indexOf(br)) % j.size();
		}
		return 0;
	}

	private int getPuntos() {
		int ptos = 0, c = 0, i = 0, p = 0;

		for (JugadorServidor or : j) {
			p = ((JugadorServidorBrisca) or).recibirPuntos();
			if (p > ptos) {
				ptos = p;
				i = c;
			}
			c++;

		}

		return i;
	}

}
