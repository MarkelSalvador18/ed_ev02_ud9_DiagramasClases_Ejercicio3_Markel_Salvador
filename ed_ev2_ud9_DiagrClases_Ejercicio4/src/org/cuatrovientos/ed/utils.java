package org.cuatrovientos.ed;

import java.util.Scanner;

public class utils {

		Scanner linea = new Scanner (System.in);
		
    public static int show_menu() {

        Scanner scan = new Scanner(System.in);

        System.out.println("*****Welcome*****");
        System.out.println("0:Salir");
        System.out.println("1:Añadir");
        System.out.println("2:Borrar");
        System.out.println("3:Mostrar total");
        System.out.println("Elige...: ");
        return Integer.parseInt(scan.nextLine());
    }
    public static void state_machine(int opcion, invoice factura) {

        Scanner linea = new Scanner(System.in);

        switch (opcion) {
        case 1:
            System.out.print("Introduce un nombre: ");
            String name = linea.nextLine();
            System.out.print("Introduce una cantidad: ");
            int qty = Integer.parseInt(linea.nextLine());
            System.out.print("Introdue un precio: ");
            float price = Float.parseFloat(linea.nextLine());

            factura.add(new product(name, qty, price));
            break;

        case 2:
            System.out.print("Índice para borrar: ");
            int index = Integer.parseInt(linea.nextLine());
            factura.remove(index);
            break;

        case 3:
            System.out.println("Factura total: " + factura.total());
            break;
        }
    }
}
