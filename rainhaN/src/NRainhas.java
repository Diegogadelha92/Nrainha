public class NRainhas {

    private int n;
    private int[] tabuleiro;

    public NRainhas(int n) {
        this.n = n;
        this.tabuleiro = new int[n];
    }

    public boolean resolver() {
        return colocarRainha(0);
    }

    private boolean colocarRainha(int linha) {

        if (linha == n) {
            return true;
        }

        for (int coluna = 0; coluna < n; coluna++) {
            if (posicaoSegura(linha, coluna)) {
                tabuleiro[linha] = coluna;

                if (colocarRainha(linha + 1)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean posicaoSegura(int linha, int coluna) {
        for (int i = 0; i < linha; i++) {
            int outraColuna = tabuleiro[i];

            if (outraColuna == coluna) {
                return false;
            }

            if (Math.abs(i - linha) == Math.abs(outraColuna - coluna)) {
                return false;
            }
        }
        return true;
    }

    public void imprimirSolucao() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (tabuleiro[i] == j) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 8;
        NRainhas problema = new NRainhas(n);

        if (problema.resolver()) {
            System.out.println("Solução encontrada:");
            problema.imprimirSolucao();
        } else {
            System.out.println("Não existe solução.");
        }
    }
}