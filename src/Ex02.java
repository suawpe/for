void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número (0 para parar): ");
    int valorDigitado= sc.nextInt();

    int maior = valorDigitado;
    int menor = valorDigitado;

    while (valorDigitado != 0) {
        IO.println("Digite um número (0 para parar): ");
        valorDigitado = sc.nextInt();

        if (valorDigitado != 0) {
            if (valorDigitado > maior) maior = valorDigitado;
            if (valorDigitado < menor) menor = valorDigitado;
        }
    }

    IO.println("Maior: " + maior);
    IO.println("Menor: " + menor);
}