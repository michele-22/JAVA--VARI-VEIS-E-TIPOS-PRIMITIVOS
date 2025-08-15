//segunda atividade 2 quetões

public class BalancoTrimestral {
    public static void main(String[] args) {

        // a, b, c) Variáveis com os gastos de cada mês
        int gastosJaneiro = 15000;
        int gastosFevereiro = 23000;
        int gastosMarco = 17000;

        // d) Soma do trimestre
        int gastosTrimestre = gastosJaneiro + gastosFevereiro + gastosMarco;

        // e) Impressão do gasto total
        System.out.println("Gasto total do trimestre = " + gastosTrimestre);

        // Questão 2 - Média mensal
        int mediaMensal = gastosTrimestre / 3;
        System.out.println("Valor da média mensal = " + mediaMensal);
    }
}
