package revisao.main;

public class Revisao02 {
    public static void main(String[] args) {
        float metaVendas = 1500.50f;
        long codigoVendedor = 987654321L;
        double[] vendasSemana = {450.00, 0.0, -120.00, 820.5, 390.0, 0.0, 610.0};

        double totalVendas = 0.0;

        for (int i = 0; i < vendasSemana.length; i++) {
            if (vendasSemana[i] < 0) {
                System.out.println("Erro de lançamento detectado no dia " + i);
                break;
            }
            if (vendasSemana[i] == 0.0) {
                continue;
            }
            totalVendas += vendasSemana[i];

        }
        System.out.println(totalVendas);

        String statusMeta = totalVendas >= metaVendas ? "Meta Batida!" : "Meta não atingida.";
        System.out.println(statusMeta);

        char categoria = 'B';

        switch (categoria){
            case 'A':
                System.out.println("Comissão de 15%");
                break;
            case 'B':
                System.out.println("Comissão de 10%");
                break;
            case 'C':
                System.out.println("Comissão de 5%");
                break;
            default:
                System.out.println("Categoria inválida");
        }
        int[][] estoqueLoja = {{10, 0, 5}, {3, 8, 0}};
        for (int i = 0; i < estoqueLoja.length; i++) {
            for (int j = 0; j < estoqueLoja[i].length; j++) {
                if (estoqueLoja[i][j] == 0) {
                    System.out.println("Produto zerado na loja " + i + ", Posição " + j);
                }
            }
        }
    }
}
