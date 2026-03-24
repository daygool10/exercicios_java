//Daiane Cristina Rocha
// RA: 2760482511041
//Bruno Enrique Medeiros Costa
//RA: 2760482511001

// 1) Lista encadeada
void main() {
    Scanner scanner = new Scanner(System.in);
    ListaLigada lista = new ListaLigada();

    System.out.println("Quantos valores deseja inserir? ");
    int n = scanner.nextInt();

    for(int i = 0; i < n; i++){
        System.out.println("Digite um valor: ");
        int valor = scanner.nextInt();
        lista.adicionar(valor);
    }

    System.out.println("\n");
    lista.listarLista();

    lista.remover();

    System.out.println("\n apos remover o primeiro: ");
    lista.listarLista();

    System.out.println("\nLista esta vazia? " + lista.ehVazia());

    scanner.close();

}

// 2) a) classe com o metodo adicionar
class ListaLigada {
    private LinkedList<Integer> lista;

    public ListaLigada(){
        lista = new LinkedList<>();
    }

    public void adicionar(int value){
        lista.add(value);
    }

    public void remover(){
        if(!lista.isEmpty()){
            lista.removeFirst();
        } else {
            System.out.println("Lista vazia, nao ha o que remover");
        }
    }

    public boolean ehVazia(){
        return lista.isEmpty();
    }

    public void listarLista(){
        if(lista.isEmpty()){
            System.out.println("Lista Vazia");
        } else {
            for(int valor : lista){
                System.out.print(valor + " -> ");
            }

            System.out.println("Null");
        }
    }


}
