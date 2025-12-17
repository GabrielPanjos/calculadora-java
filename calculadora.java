import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número");

        float n1 = lerFloat(scanner, "Digite o primeiro número:");
        float n2 = lerFloat(scanner, "Digite o segundo número:");

        menu(scanner, n1, n2);

        scanner.close();

    }

    public static void menu(Scanner scanner, float n1, float n2) {
        System.out.println("1. Somar\n2. Subtrair\n3. Multiplicar");
        System.out.println("Escolha uma opção: ");
        int escolha = Integer.parseInt(scanner.nextLine());

        switch (escolha) {
            case 1:
                somar(n1, n2);
                break;
            case 2:
                subtrair(n1, n2);
                break;
            case 3:
                multiplicar(n1, n2);
                break;
        }
    }

    public static float lerFloat(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem + " ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Entrada inválida! Não digite apenas espaços.");
                continue;
            }

            try {
                return Float.parseFloat(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
            }
        }
    }

    public static void somar(float n1, float n2) {
        System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
    }

    public static void subtrair(float n1, float n2) {
        System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
    }

    public static void multiplicar(float n1, float n2) {
        System.out.println(n1 + " x " + n2 + " = " + (n1 * n2));
    }
}