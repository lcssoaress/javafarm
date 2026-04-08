package br.com.joaocarloslima;

public class Fazenda {

    public static final int LINHAS = 13;
    public static final int COLUNAS = 13;

    private final Terreno[][] terrenos;
    private final Celeiro celeiro;

    public Fazenda() {
        terrenos = new Terreno[LINHAS][COLUNAS];
        for (int x = 0; x < LINHAS; x++) {
            for (int y = 0; y < COLUNAS; y++) {
                terrenos[x][y] = new Terreno();
            }
        }
        celeiro = new Celeiro(50);
        inicializarCeleiro();
    }

    public Terreno getTerreno(int x, int y) {
        validarPosicao(x, y);
        return terrenos[x][y];
    }

    public Celeiro getCeleiro() {
        return celeiro;
    }

    public void plantarBatata(int x, int y) {
        if (!celeiro.possuiBatata()) {
            throw new IllegalStateException("Não há batatas no celeiro");
        }
        Terreno terreno = getTerreno(x, y);
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno ocupado");
        }
        terreno.plantarBatata(new Batata());
        celeiro.consumirBatata();
    }

    public void plantarCenoura(int x, int y) {
        if (!celeiro.possuiCenoura()) {
            throw new IllegalStateException("Não há cenouras no celeiro");
        }
        Terreno terreno = getTerreno(x, y);
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno ocupado");
        }
        terreno.plantarCenoura(new Cenoura());
        celeiro.consumirCenoura();
    }

    public void plantarMorango(int x, int y) {
        if (!celeiro.possuiMorango()) {
            throw new IllegalStateException("Não há morangos no celeiro");
        }
        Terreno terreno = getTerreno(x, y);
        if (terreno.estaOcupado()) {
            throw new IllegalStateException("Terreno ocupado");
        }
        terreno.plantarMorango(new Morango());
        celeiro.consumirMorango();
    }

    public void colher(int x, int y) {
        Terreno terreno = getTerreno(x, y);
        terreno.colher(celeiro);
    }

    public void ciclo() {
        for (int x = 0; x < LINHAS; x++) {
            for (int y = 0; y < COLUNAS; y++) {
                Terreno terreno = terrenos[x][y];
                if (terreno.estaOcupado()) {
                    Produto produto = terreno.getProduto();
                    if (produto != null) {
                        produto.crescer();
                    }
                }
            }
        }
    }

    private void inicializarCeleiro() {
        for (int i = 0; i < 5; i++) {
            celeiro.armazenarBatata();
            celeiro.armazenarCenoura();
            celeiro.armazenarMorango();
        }
    }

    private void validarPosicao(int x, int y) {
        if (x < 0 || x >= COLUNAS || y < 0 || y >= LINHAS) {
            throw new IllegalArgumentException("Posição do terreno inválida");
        }
    }
}
