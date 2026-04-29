void main() {
    int somaImpares = 0;

    for (int numero = 1; numero <= 20; numero++) {
        if (numero % 2 != 0) {
            somaImpares += numero;
        }
    }

    IO.println("Soma dos ímpares de 1 a 20: " + somaImpares);
}