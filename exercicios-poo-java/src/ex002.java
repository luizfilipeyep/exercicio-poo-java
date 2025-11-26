/*
Leônidas é constantemente questionado sobre quantos soldados dos seus 300 espartanos irão enfrentar

Ajude Leônidas fazendo um pequeno jogo de adivinhação em que o jogador deve dar um palpite. Se o palpite for abaixo ou acima do valor correto, imprima mensagens adequadas informando o fato

Valor correto: 10.000
*/
void main() {
    Scanner teclado = new Scanner(System.in);

    System.out.println("Digite seu palpite: ");
    int palpite = teclado.nextInt();
    int valorCorreto = 10000;

    while(palpite != valorCorreto) {
        if (palpite > valorCorreto) {
            System.out.println("Um pouco menos...");
        }
        else {
            System.out.println("Um pouco mais...");
        }
        palpite = teclado.nextInt();
    }

    System.out.println("Parábens, você acertou!");
}