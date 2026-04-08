package br.com.joaocarloslima;

public abstract class Produto {

    protected int tamanho;
    protected int tempoVida;
    protected final int tempoCrescimento;
    protected final String tipo;

    protected Produto(int tempoCrescimento, String tipo) {
        this.tamanho = 1;
        this.tempoVida = 0;
        this.tempoCrescimento = tempoCrescimento;
        this.tipo = tipo;
    }

    public void crescer() {
        tempoVida++;
        if (tamanho < 4 && tempoVida % tempoCrescimento == 0) {
            tamanho++;
        }
    }

    public boolean podeColher() {
        return tamanho == 4;
    }

    public int getTamanho() {
        return tamanho;
    }

    public int getTempoVida() {
        return tempoVida;
    }

    public String getImagem() {
        return "images/" + tipo + tamanho + ".png";
    }
}
