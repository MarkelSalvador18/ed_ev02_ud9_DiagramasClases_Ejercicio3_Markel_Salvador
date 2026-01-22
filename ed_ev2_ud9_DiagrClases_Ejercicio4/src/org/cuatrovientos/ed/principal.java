package org.cuatrovientos.ed;

import java.util.Scanner;

public class principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int option = 0;
		Scanner linea = new Scanner(System.in);
		invoice factura = new invoice("Markel");
		
		do {
			// Show menu
			option = utils.show_menu();
			// State machine
			utils.state_machine(option, factura);
			
			
		} while (option != 0);
		
	}

}
