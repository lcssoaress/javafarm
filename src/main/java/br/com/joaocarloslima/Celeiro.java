package br.com.joaocarloslima;

public class Celeiro {

    private final int capacidade;
    private int qtdBatatas;
    private int qtdCenouras;
    private int qtdMorangos;

    public Celeiro(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade do celeiro deve ser maior que zero");
        }
        this.capacidade = capacidade;
    }

    public void armazenarBatata() {
        armazenarUnidades(2);
        qtdBatatas += 2;
    }

    public void armazenarCenoura() {
        armazenarUnidades(2);
        qtdCenouras += 2;
    }

    public void armazenarMorango() {
        armazenarUnidades(2);
        qtdMorangos += 2;
    }

    public void consumirBatata() {
        if (qtdBatatas <= 0) {
            throw new IllegalStateException("Não há batatas para consumir");
        }
        qtdBatatas--;
    }

    public void consumirCenoura() {
        if (qtdCenouras <= 0) {
            throw new IllegalStateException("Não há cenouras para consumir");
        }
        qtdCenouras--;
    }

    public void consumirMorango() {
        if (qtdMorangos <= 0) {
            throw new IllegalStateException("Não há morangos para consumir");
        }
        qtdMorangos--;
    }

    public int getEspacoDisponivel() {
        return capacidade - getOcupacaoTotal();
    }

    public double getOcupacao() {
        return capacidade == 0 ? 0 : (double) getOcupacaoTotal() / capacidade;
    }

    public boolean celeiroCheio() {
        return getEspacoDisponivel() == 0;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getQtdBatatas() {
        return qtdBatatas;
    }

    public int getQtdCenouras() {
        return qtdCenouras;
    }

    public int getQtdMorangos() {
        return qtdMorangos;
    }

    public boolean possuiBatata() {
        return qtdBatatas > 0;
    }

    public boolean possuiCenoura() {
        return qtdCenouras > 0;
    }

    public boolean possuiMorango() {
        return qtdMorangos > 0;
    }

    private int getOcupacaoTotal() {
        return qtdBatatas + qtdCenouras + qtdMorangos;
    }

    private void armazenarUnidades(int unidades) {
        if (getEspacoDisponivel() < unidades) {
            throw new IllegalStateException("Celeiro está cheio");
        }
    }
}
