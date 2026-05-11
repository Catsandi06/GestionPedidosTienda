package net.salesianos;

import net.salesianos.pedido.Pedido;
import net.salesianos.pedido.PedidoNacional;

public class App {
    public static void main(String[] args) {
        Pedido pedidoBase = new Pedido("P", "Lucia", 80);
        System.out.println("--- Informacion de pedidoBase ---");
        System.out.println(pedidoBase.mostrarInfo());
        System.out.println();

        System.out.println("El pedido es valido? " + pedidoBase.esPedidoValido());
        System.out.println();

        System.out.println("Aplicando descuento del 10%...");
        pedidoBase.aplicarDescuento(10);
        System.out.println();

        System.out.println("--- Informacion de pedidoBase tras descuento ---");
        System.out.println(pedidoBase.mostrarInfo());
        System.out.println();

        System.out.println(Pedido.mostrarTotalPedidos());
        System.out.println();

        PedidoNacional pedidoRapido = new PedidoNacional("P", "Mario", 120, 6, true);
        System.out.println("--- Informacion de pedidoRapido ---");
        System.out.println(pedidoRapido.mostrarInfo());
        System.out.println();

        System.out.println("Cambiando urgencia...");
        pedidoRapido.cambiarUrgencia();
        System.out.println();

        System.out.println("--- Informacion de pedidoRapido tras cambio de urgencia ---");
        System.out.println(pedidoRapido.mostrarInfo());
        System.out.println();

        System.out.println("El pedido rapido es valido? " + pedidoRapido.esPedidoValido());
        System.out.println();

        System.out.println(Pedido.mostrarTotalPedidos());
        System.out.println();
    }
}
