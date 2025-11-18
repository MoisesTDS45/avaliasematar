import java.util.Locale;
import java.util.Scanner;

    {

    //======== FUNÇÕES DE CONVERSÃO =========//

    public static double celsiusParaFahrenheit(double c) { return (c * 9.0/5.0) + 32.0; }
    public static double celsiusParaKelvin(double c)     { return c + 273.15; }
    public static double celsiusParaRankine(double c)    { return (c + 273.15) * 9.0/5.0; }
    public static double celsiusParaReaumur(double c)    { return c * 0.8; }
    public static double celsiusParaNewton(double c)     { return c * 0.33; }

    public static double fahrenheitParaCelsius(double f) { return (f - 32.0) * 5.0/9.0; }
    public static double kelvinParaCelsius(double k)     { return k - 273.15; }
    public static double rankineParaCelsius(double r)    { return (r - 491.67) * 5.0/9.0; }
    public static double reaumurParaCelsius(double re)   { return re / 0.8; }
    public static double newtonParaCelsius(double n)     { return n / 0.33; }

    //======== LEITURA SEGURA =========//

    private static int lerInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um inteiro.");
            }
        }
    }

    private static double lerDouble(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try { return Double.parseDouble(sc.nextLine().trim().replace(',', '.')); }
            catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número decimal.");
            }
        }
    }

    //============ PROGRAMA PRINCIPAL ============//

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========= CONVERSOR DE TEMPERATURA =========");
            System.out.println("1 - Converter a partir de Celsius");
            System.out.println("2 - Converter a partir de Fahrenheit");
            System.out.println("3 - Converter a partir de Kelvin");
            System.out.println("4 - Converter a partir de Rankine");
            System.out.println("5 - Converter a partir de Réaumur");
            System.out.println("6 - Converter a partir de Newton");
            System.out.println("0 - Sair");
            System.out.println("============================================");

            opcao = lerInt(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1 -> {
                    double c = lerDouble(scanner, "\nDigite °C: ");
                    System.out.printf("Fahrenheit: %.2f °F%n", celsiusParaFahrenheit(c));
                    System.out.printf("Kelvin: %.2f K%n", celsiusParaKelvin(c));
                    System.out.printf("Rankine: %.2f °R%n", celsiusParaRankine(c));
                    System.out.printf("Réaumur: %.2f °Re%n", celsiusParaReaumur(c));
                    System.out.printf("Newton: %.2f °N%n", celsiusParaNewton(c));
                }
                case 2 -> {
                    double f = lerDouble(scanner, "\nDigite °F: ");
                    double c = fahrenheitParaCelsius(f);
                    System.out.printf("Celsius: %.2f °C%n", c);
                    System.out.printf("Kelvin: %.2f K%n", celsiusParaKelvin(c));
                    System.out.printf("Rankine: %.2f °R%n", celsiusParaRankine(c));
                    System.out.printf("Réaumur: %.2f °Re%n", celsiusParaReaumur(c));
                    System.out.printf("Newton: %.2f °N%n", celsiusParaNewton(c));
                }
                case 3 -> {
                    double k = lerDouble(scanner, "\nDigite K: ");
                    if (k < 0) {
                        System.out.println("Kelvin não pode ser negativo.");
                        break;
                    }
                    double c = kelvinParaCelsius(k);
                    System.out.printf("Celsius: %.2f °C%n", c);
                    System.out.printf("Fahrenheit: %.2f °F%n", celsiusParaFahrenheit(c));
                    System.out.printf("Rankine: %.2f °R%n", celsiusParaRankine(c));
                    System.out.printf("Réaumur: %.2f °Re%n", celsiusParaReaumur(c));
                    System.out.printf("Newton: %.2f °N%n", celsiusParaNewton(c));
                }
                case 4 -> {
                    double r = lerDouble(scanner, "\nDigite °R (Rankine): ");
                    double c = rankineParaCelsius(r);
                    System.out.printf("Celsius: %.2f °C%n", c);
                    System.out.printf("Fahrenheit: %.2f °F%n", celsiusParaFahrenheit(c));
                    System.out.printf("Kelvin: %.2f K%n", celsiusParaKelvin(c));
                }
                case 5 -> {
                    double re = lerDouble(scanner, "\nDigite °Re (Réaumur): ");
                    double c = reaumurParaCelsius(re);
                    System.out.printf("Celsius: %.2f °C%n", c);
                    System.out.printf("Fahrenheit: %.2f °F%n", celsiusParaFahrenheit(c));
                    System.out.printf("Kelvin: %.2f K%n", celsiusParaKelvin(c));
                }
                case 6 -> {
                    double n = lerDouble(scanner, "\nDigite °N (Newton): ");
                    double c = newtonParaCelsius(n);
                    System.out.printf("Celsius: %.2f °C%n", c);
                    System.out.printf("Fahrenheit: %.2f °F%n", celsiusParaFahrenheit(c));
                    System.out.printf("Kelvin: %.2f K%n", celsiusParaKelvin(c));
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
