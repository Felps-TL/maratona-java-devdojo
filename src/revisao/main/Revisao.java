package revisao.main;

public class Revisao {
    public static void main(String[] args) {
        double[][] notasTurma = new double[3][];
        notasTurma[0] = new double[2];
        notasTurma[1] = new double[4];
        notasTurma[2] = new double[3];
        notasTurma[0][0] = 8.75;
        notasTurma[0][1] = 7.5;

        double[] backupTurma0 = notasTurma[0];
        backupTurma0[0] = 10.0;

        for (double[] turma : notasTurma){
            for (double nota : turma) {
                System.out.print((int) nota + " ");
            }
            System.out.println();
        }
    }
}