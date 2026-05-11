package net.salesianos.pedido;

public class Pedido {
    private String codigo;
    private String cliente;
    private double importeBase;
    private static int totalPedidos = 0;

    public Pedido(String codigo, String cliente, double importeBase) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.importeBase = importeBase;
        totalPedidos++;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getImporteBase() {
        return importeBase;
    }

    public void setImporteBase(double importeBase) {
        this.importeBase = importeBase;
    }

    public static int getTotalPedidos() {
        return totalPedidos;
    }

    public double calcularImporteFinal() {
        return importeBase;
    }

    public boolean esPedidoValido() {
        if (codigo == null || codigo.isEmpty()) {
            return false;
        }
        if (cliente == null || cliente.isEmpty()) {
            return false;
        }
        if (importeBase <= 0) {
            return false;
        }
        return true;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0 || porcentaje >= 100) {
            return false;
        }
        importeBase = importeBase * (1 - porcentaje / 100);
        return true;
    }

    public String mostrarInfo() {
        return "Codigo: " + codigo + "\nCliente: " + cliente + "\nImporte base: " + importeBase + "\nImporte final: " + calcularImporteFinal();
    }

    public static String mostrarTotalPedidos() {
        return "Total de pedidos creados: " + totalPedidos;
    }
}
