package Cliente;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.List;

import LN.PartidaBrisca;
import MD.CartaEspanyolaBrisca;
import MD.Carta;

public class InterfazConsola {

	private DataInputStream in;

	public InterfazConsola() {
		in = new DataInputStream(System.in);
		int op = 3;

		do {
			op = menu();
			if (op == 1) {
				PartidaBrisca();
			}
		} while (op != 0);
	}

	private int menu() {

		int op = 3;

		do {
			System.out.println(" === MENU ===");
			System.out.println("\t0.Salir");
			System.out.println("\t1.Brisca");
			System.out.print("\nOPCION: ");
			try {
				op = Integer.parseInt(in.readLine());
			} catch (NumberFormatException e) {
				e.printStackTrace();
			} catch (IOException io) {
				io.printStackTrace();
			}
		} while (op != 0 && op != 1);

		return op;

	}

	private void PartidaBrisca() {
		PartidaBrisca pb = new PartidaBrisca();
		List<CartaEspanyolaBrisca> cartas;
		boolean fin = false;

		while (!pb.cerrada() && !pb.isVacio()) {
			System.out.println("~~ TRIUNFO ~~ " + pb.triunfo());
			if ((cartas = pb.mostrarMesa()) != null && !cartas.isEmpty()) {
				System.out.println("\t*** MESA ***");
				mostrarCartasB(cartas);
				System.out.println("\t***      ***");
			}
			System.out.println("\n ### CARTAS ###");
			mostrarCartas(pb.mostrarCartas());
			System.out.println(" ###        ###");
			pb.elegirCarta(leerCarta(pb.mostrarCartas()));
			pb.anyadirCartasGanadas();
			if (!fin) {
				fin = !pb.ponerCarta();
			}
		}

		if (!pb.cerrada()) {
			System.out.println(pb.determinarGanador() ? "GANASTE" : "PERDISTE");
			pb.cerrar();
		}
	}

	private void mostrarCartas(List<Carta> list) {
		for (Carta c : list) {
			System.out.println("\t\t" + c);
		}
	}

	private void mostrarCartasB(List<CartaEspanyolaBrisca> list) {
		for (Carta c : list) {
			System.out.println("\t\t" + c);
		}
	}

	@SuppressWarnings("deprecation")
	private CartaEspanyolaBrisca leerCarta(List<Carta> l) {
		CartaEspanyolaBrisca c = null;
		int op = 5;
		do {
			System.out.print("\nOPCION: ");
			try {
				op = Integer.parseInt(in.readLine());
			} catch (IOException io) {
			}
			if (op >= 0 && op < l.size()) {
				c = (CartaEspanyolaBrisca) l.get(op);
			}
		} while (c == null);

		return c;
	}

}
