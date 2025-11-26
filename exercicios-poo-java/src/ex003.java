/*
    Leia uma sequência de N strings e as imprima em ordem reversa. Utilize um método.
*/

void main() {
    ArrayList<String> listaNomes = new ArrayList<String>();
    Scanner teclado = new Scanner(System.in);

    System.out.println("Digite a quantidade de nomes: ");
    int qtd = teclado.nextInt();

    String nome;

    for (int i=0; i<qtd; i++) {
        nome = teclado.next();
        listaNomes.add(nome);
    };

    /*
    for (int i=listaNomes.size()-1;  i>=0; i--) {
        System.out.println(listaNomes.get(i));
    };
    */

    System.out.println("Ordem normal: ");
    System.out.println(listaNomes);

    Collections.reverse(listaNomes);

    System.out.println("Ordem inversa: ");
    System.out.println(listaNomes);
}