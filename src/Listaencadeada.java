//Daiane Cristina Rocha
// RA: 2760482511041
void main() {
    LinkedList<String> lista = new LinkedList<String>();

    Scanner scanner = new Scanner(System.in);

    System.out.println("Quantos dados quer inserir na lista?\n");
    int num = scanner.nextInt();
    scanner.nextLine();

    for(int i = 0; i < num; i++){
        System.out.print("digite: ");
        String valor = scanner.nextLine();
        lista.add(valor);
    }

    System.out.println("Lista final: ");
    System.out.println(lista);
}