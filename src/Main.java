public class Main {

    public static void main(String[] args) {

        System.out.println("--- Teste 1: Construtor Padrão ---");
        SalaDeAula turmaPadrao = new SalaDeAula();
        turmaPadrao.imprimirInformacoes();

        System.out.println("Todas as notas >= 0? " + turmaPadrao.verificarNotasAcima(0));
        System.out.println("Todas as notas >= 1? " + turmaPadrao.verificarNotasAcima(1));

        System.out.println("\n--- Teste 2: Construtor Parametrizado ---");

        int[][] notasTurmaA = {
                { 8, 7, 9 },
                { 10, 8, 8 },
                { 6, 7, 5 }
        };

        SalaDeAula turmaA = new SalaDeAula("Turma A - Programação", notasTurmaA);
        turmaA.imprimirInformacoes();

        System.out.println("Todas as notas >= 5? " + turmaA.verificarNotasAcima(5));
        System.out.println("Todas as notas >= 6? " + turmaA.verificarNotasAcima(6));
    }
}