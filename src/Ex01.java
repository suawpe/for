void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número: ");
    long numero = sc.nextInt();

    long resultadoFatorial = 1;

    for (long contador = 1; contador <= numero; contador++) {
        long resultadoAnterior = resultadoFatorial;
        resultadoFatorial = resultadoFatorial * contador;

        IO.println(resultadoAnterior + " × " + contador + " = " + resultadoFatorial);
    }

    IO.println("Resultado final: " + resultadoFatorial);
}