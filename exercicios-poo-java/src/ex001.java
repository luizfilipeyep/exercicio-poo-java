// Obtenha a entrada padrão peso (int), a altura (double) e imprima o IMC (Índice de Massa Corpórea)
// IMC = peso em quilogramas dividido pela altura em metros elevada ao quadrado

void main() {
    int peso;
    double altura;

    System.out.println("Digite Peso seguido de Altura: ");
    Scanner teclado = new Scanner(System.in);
    peso = teclado.nextInt();
    altura = teclado.nextDouble();

    double imc = peso / (altura * altura);

    System.out.printf("IMC: %.2f", imc);
}