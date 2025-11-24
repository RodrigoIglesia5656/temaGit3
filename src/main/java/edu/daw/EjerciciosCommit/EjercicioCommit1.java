package edu.daw.EjerciciosCommit;

public class EjercicioCommit1 {

	public static void main(String[] args) {

		int numero = 0;

		while (numero < 100) {
			numero++;
			System.out.println(numero);
		}

		saluda();
		saluda2();
		saluda3();
	}

	private static void saluda() {
		System.out.println("Saludo 1");

	}

	private static void saluda2() {
		System.out.println("Saludo 2");
	}

	private static void saluda3() {
		System.out.println("Saludo 3");
	}
}
