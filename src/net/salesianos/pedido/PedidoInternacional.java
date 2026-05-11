package net.salesianos.pedido;

public class PedidoInternacional extends Pedido {
    private String paisDestino;
    private boolean aduanas;

    public PedidoInternacional(String codigo, String cliente, double importeBase, String paisDestino, boolean aduanas) {
        super(codigo, cliente, importeBase);
        this.paisDestino = paisDestino;
        this.aduanas = aduanas;
    }

    public String getPaisDestino() {
        return paisDestino;
    }

    public void setPaisDestino(String paisDestino) {
        this.paisDestino = paisDestino;
    }

    public boolean isAduanas() {
        return aduanas;
    }

    public void setAduanas(boolean aduanas) {
        this.aduanas = aduanas;
    }

    @Override
    public double calcularImporteFinal() {
        double importeFinal = getImporteBase();
        importeFinal += 25;
        if (aduanas) {
            importeFinal += getImporteBase() * 0.12;
        }
        if ("Suiza".equals(paisDestino) || "Noruega".equals(paisDestino)) {
            importeFinal += 18;
        }
        if (getImporteBase() > 200) {
            importeFinal -= 10;
        }
        return importeFinal;
    }

    public boolean requiereRevisionAduanera() {
        if (aduanas) {
            return true;
        }
        if (!"Francia".equals(paisDestino) && !"Portugal".equals(paisDestino) && !"Italia".equals(paisDestino)) {
            return true;
        }
        return false;
    }

    @Override
    public String mostrarInfo() {
        return "Cliente: " + getCliente() + "\nPais de destino: " + paisDestino + "\nAduanas: " + (aduanas ? "Si" : "No") + "\nImporte final: " + calcularImporteFinal();
    }
}
