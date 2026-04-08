package br.com.joaocarloslima;

public class Terreno {

    private Produto plantado;

    public void plantarBatata(Batata batata) {
        this.plantado = batata;
    }

    public void plantarCenoura(Cenoura cenoura) {
        this.plantado = cenoura;
    }

    public void plantarMorango(Morango morango) {
        this.plantado = morango;
    }

    public boolean estaOcupado() {
        return plantado != null;
    }

    public void colher(Celeiro celeiro) {
        if (plantado == null) {
            throw new IllegalStateException("Terreno vazio");
        }
        if (!plantado.podeColher()) {
            throw new IllegalStateException("Produto ainda não pode ser colhido");
        }
        if (plantado instanceof Batata) {
            celeiro.armazenarBatata();
        } else if (plantado instanceof Cenoura) {
            celeiro.armazenarCenoura();
        } else if (plantado instanceof Morango) {
            celeiro.armazenarMorango();
        }
        plantado = null;
    }

    public Batata getBatata() {
        return plantado instanceof Batata ? (Batata) plantado : null;
    }

    public Cenoura getCenoura() {
        return plantado instanceof Cenoura ? (Cenoura) plantado : null;
    }

    public Morango getMorango() {
        return plantado instanceof Morango ? (Morango) plantado : null;
    }

    public Produto getProduto() {
        return plantado;
    }
}
