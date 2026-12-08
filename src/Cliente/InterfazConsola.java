package Cliente;

import java.util.List;
import java.util.Scanner;

import LN.PartidaBrisca;
import MD.CartaEspanyolaBrisca;
import MD.Carta;

public class InterfazConsola {

	private Scanner in;

	public InterfazConsola() {
		in = new Scanner(System.in);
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
				op = Integer.parseInt(in.nextLine());
			} catch (NumberFormatException e) {}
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
			if (pb.cerrada()) {
				break;
			}
			pb.anyadirCartasGanadas();
			if (!fin) {
				fin = !pb.ponerCarta();
			}
		}

		if (!pb.cerrada()) {
			System.out.println(pb.determinarGanador() ? "GANASTE" : "PERDISTE");
		} else {
			System.out.println("CONEXION CERRADA ABRUPTAMENTE");
		}
		pb.cerrar();
	}

	private void mostrarCartas(List<Carta> list) {
		int i = 0;
		for (Carta c : list) {
			System.out.println("\t\t" + i + ". " + c);
			i++;
		}
	}

	private void mostrarCartasB(List<CartaEspanyolaBrisca> list) {
		for (Carta c : list) {
			System.out.println("\t\t" + c);
		}
	}
	
	private CartaEspanyolaBrisca leerCarta(List<Carta> l) {
		CartaEspanyolaBrisca c = null;
		int op = -1;
		do {
			System.out.print("\nOPCION: ");
			try {
			op = Integer.parseInt(in.nextLine());
			}catch(NumberFormatException num) {}
			if (op >= 0 && op < l.size()) {
				c = (CartaEspanyolaBrisca) l.get(op);
			}
		} while (c == null);

		return c;
	}

}
