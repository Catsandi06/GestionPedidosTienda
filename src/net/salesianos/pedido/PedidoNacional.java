package net.salesianos.pedido;

public class PedidoNacional extends Pedido {
    private double peso;
    private boolean urgente;

    public PedidoNacional(String codigo, String cliente, double importeBase, double peso, boolean urgente) {
        super(codigo, cliente, importeBase);
        this.peso = peso;
        this.urgente = urgente;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    @Override
    public double calcularImporteFinal() {
        double importeFinal = getImporteBase();
        if (peso <= 2) {
            importeFinal += 5;
        } else if (peso <= 10) {
            importeFinal += 12;
        } else {
            importeFinal += 20;
        }
        if (urgente) {
            importeFinal += 15;
        }
        return importeFinal;
    }

    public boolean cambiarUrgencia() {
        this.urgente = !this.urgente;
        return this.urgente;
    }

    @Override
    public String mostrarInfo() {
        return "Codigo: " + getCodigo() + "\nPeso: " + peso + " kg\nUrgente: " + (urgente ? "Si" : "No") + "\nImporte final: " + calcularImporteFinal();
    }
}
