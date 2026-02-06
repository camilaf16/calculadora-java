import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("== MENU DA CALCULADORA ==\n");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Potência");
            System.out.println("6 - Raiz Quadrada");
            System.out.println("7 - Arredondar");
            System.out.println("8 - Maior e menor");
            System.out.println("9 - Valor Absoluto");
            System.out.println("10 - Número Aleatório");
            System.out.println("0 - Sair");

            System.out.println("\n Escolha uma opção: ");
            opcao = input.nextInt();

            switch (opcao) {

                case 1:
                    // SOMA
                    System.out.println("Digite dois números: ");
                    double a = input.nextDouble();
                    double b = input.nextDouble();
                    System.out.println("Resultado da Soma: " + (a + b));
                    break;

                case 2:
                    // SUBTRAÇÃO
                    System.out.println("Digite dois números: ");
                    double c = input.nextDouble();
                    double d = input.nextDouble();
                    System.out.println("Resultado da Subtração: " + (c - d));
                    break;

                case 3:
                    // MULTIPLICAÇÃO
                    System.out.println("Digite dois números: ");
                    double e = input.nextDouble();
                    double f = input.nextDouble();
                    System.out.println("Resultado da Multiplicação: " + (e * f));
                    break;

                case 4:
                    // DIVISÃO
                    System.out.println("Digite dois número: ");
                    double g = input.nextDouble();
                    double h = input.nextDouble();
                    System.out.println("Resultado da Divisão: " + (g / h));
                    break;

                case 5:
                    // POTÊNCIA
                    System.out.println("Digite a base: ");
                    double i = input.nextDouble();
                    System.out.println("Digite o expoente: ");
                    double j = input.nextDouble();
                    System.out.println("Resultado da Potência: " + Math.pow(i, j));
                    break;

                case 6:
                    // RAIZ QUADRADA
                    System.out.println("Digite um número: ");
                    double k = input.nextDouble();
                    if (k >= 0) {
                        System.out.println("Raiz Quadrada: " + Math.sqrt(k));
                    } else {
                        System.out.println("Não há raiz.");
                    }
                    break;

                case 7:
                    // ARREDONDAR
                    System.out.println("Digite um número: ");
                    double l = input.nextDouble();

                    System.out.println("Arredondando para cima: " + Math.ceil(l));
                    System.out.println("Arredondando para baixo: " + Math.floor(l));
                    System.out.println("Arredondando para inteiro mais próximo: " + Math.rint(l));
                    break;

                case 8:
                    // MAIOR E MENOR
                    System.out.println("Digite dois números: ");
                    double m = input.nextDouble();
                    double n = input.nextDouble();
                    System.out.println("Maior: " + Math.max(m, n));
                    System.out.println("Menor: " + Math.min(m, n));
                    break;

                case 9:
                    // VALOR ABSOLUTO
                    System.out.println("Digite um número: ");
                    double o = input.nextDouble();
                    System.out.println("Valor Absoluto: " + Math.abs(o));
                    break;

                case 10:
                    // NÚMERO ALEATÓRIO
                    System.out.println("Digite o valor máximo: ");
                    int maximo = input.nextInt();
                    int numAleatorio = (int) (Math.random() * maximo);
                    System.out.println(("Número aleatório gerado: " + numAleatorio));
                    break;

                case 0:
                    System.out.println("Calculadora Encerrada!");
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }
        }
        while (opcao != 0);
        input.close();
    }
}
