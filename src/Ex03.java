void main() {
    Scanner scanner = new Scanner(System.in);
    IO.println("Digite um número para somar os valores até esse número:");

    int limite = scanner.nextInt();
    int soma = 0;

    for (int contador = 1; contador <= limite; contador++) {
        IO.println(contador);
        soma = soma + contador;
    }

    IO.println("Soma total: " + soma);
}