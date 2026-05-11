package net.salesianos;

import net.salesianos.pedido.Pedido;
import net.salesianos.pedido.PedidoNacional;
import net.salesianos.pedido.PedidoInternacional;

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

        PedidoInternacional pedidoExterior = new PedidoInternacional("P", "Sara", 250, "Suiza", true);
        System.out.println("--- Informacion de pedidoExterior ---");
        System.out.println(pedidoExterior.mostrarInfo());
        System.out.println();

        System.out.println("Requiere revision aduanera? " + pedidoExterior.requiereRevisionAduanera());
        System.out.println();

        System.out.println("Aplicando descuento del 5%...");
        pedidoExterior.aplicarDescuento(5);
        System.out.println();

        System.out.println("--- Informacion de pedidoExterior tras descuento ---");
        System.out.println(pedidoExterior.mostrarInfo());
        System.out.println();

        System.out.println(Pedido.mostrarTotalPedidos());
        System.out.println();

        Pedido[] tiendaOnline = { pedidoBase, pedidoRapido, pedidoExterior };

        System.out.println("========== RECORRIENDO TIENDA ONLINE ==========");
        for (int i = 0; i < tiendaOnline.length; i++) {
            System.out.println("--- Pedido " + (i + 1) + " ---");
            System.out.println(tiendaOnline[i].mostrarInfo());
            System.out.println();
        }

        double importeTotal = 0;
        int pedidosValidos = 0;
        Pedido pedidoMayorImporte = tiendaOnline[0];

        for (Pedido p : tiendaOnline) {
            importeTotal += p.calcularImporteFinal();
            if (p.esPedidoValido()) {
                pedidosValidos++;
            }
            if (p.calcularImporteFinal() > pedidoMayorImporte.calcularImporteFinal()) {
                pedidoMayorImporte = p;
            }
        }

        System.out.println("========== RESULTADOS FINALES ==========");
        System.out.println("Importe total de todos los pedidos: " + importeTotal);
        System.out.println("Numero de pedidos validos: " + pedidosValidos);
        System.out.println("Codigo del pedido con mayor importe final: " + pedidoMayorImporte.getCodigo());
        System.out.println("Importe final del pedido con mayor importe: " + pedidoMayorImporte.calcularImporteFinal());
    }
}
