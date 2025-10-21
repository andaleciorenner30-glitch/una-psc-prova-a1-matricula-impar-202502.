Renner Andalecio Gontijo 
RA:42520753



import java.util.Scanner;

public class MonitoramentoJumentos {

    // Função 1: calcula a taxa de redução da população
    public static double calcularTaxaReducao(int populacaoInicial, int populacaoAtual) {
        double taxa = (1 - (double) populacaoAtual / populacaoInicial) * 100;
        return taxa;
    }

    // Função 2: verifica se está em risco crítico
    public static boolean estaEmRiscoCritico(double taxaReducao) {
        if (taxaReducao >= 90) {
            return true;
        } else {
            return false;
        }
    }

    // Função 3: simula os abates e retorna a população restante
    public static int simularImpactoAbate(int populacaoAtual, int abatesAnuais, int anosSimulados) {
        int populacaoRestante = populacaoAtual - (abatesAnuais * anosSimulados);
        return populacaoRestante;
    }

    // Função 4: mostra o resultado final (não retorna nada)
    public static void exibirDeclaracaoFinal(int populacaoRestante, int anos) {
        System.out.println();
        System.out.println("--- RESULTADO DA SIMULAÇÃO ---");
        System.out.println("População restante após " + anos + " anos: " + populacaoRestante + " jumentos.");

        if (populacaoRestante <= 0) {
            System.out.println("ALERTA: A espécie pode ser extinta nesse ritmo!");
        } else {
            System.out.println("Ainda há esperança! É preciso continuar os cuidados.");
        }

        System.out.println("Programa de Monitoramento Finalizado.");
    }

    // Programa principal
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int populacaoInicial = 1400000;
        int populacaoAtual = 84000;
        int abatesAnuais = 50000;

        System.out.println("=== S.O.S. JUMENTO NORDESTINO ===");
        System.out.println("População inicial: " + populacaoInicial);
        System.out.println("População atual: " + populacaoAtual);
        System.out.println("Abates anuais: " + abatesAnuais);

        // Calcula a taxa de redução
        double taxaReducao = calcularTaxaReducao(populacaoInicial, populacaoAtual);
        System.out.println();
        System.out.println("Taxa de redução: " + taxaReducao + "%");

        // Verifica se está em risco crítico
        boolean riscoCritico = estaEmRiscoCritico(taxaReducao);

        if (riscoCritico == true) {
            System.out.println("Status: Espécie em RISCO CRÍTICO!");
        } else {
            System.out.println("Status: Espécie sob observação.");
        }

        // Pede ao usuário o número de anos
        System.out.println();
        System.out.print("Quantos anos deseja simular o impacto dos abates? ");
        int anosSimulados = entrada.nextInt();

        // Faz a simulação
        int populacaoRestante = simularImpactoAbate(populacaoAtual, abatesAnuais, anosSimulados);

        // Mostra o resultado final
        exibirDeclaracaoFinal(populacaoRestante, anosSimulados);

        entrada.close();
    }
}