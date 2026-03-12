//3) Array de strings
void main(){

ArrayList <String> lista1 =  new ArrayList<>();
lista1.add("preto");
lista1.add("amarelo");
lista1.add("verde");
lista1.add("azul");
lista1.add("violeta");
lista1.add("prata");

ArrayList <String> lista2 = new ArrayList<>();
lista2.add("dourado");
lista2.add("branco");
lista2.add("marrom");
lista2.add("azul");
lista2.add("cinza");
lista2.add("prata");

lista1.addAll(lista2);
lista2.clear();
imprimirLista(lista1);
System.out.print("\n");

converterMaiusculo(lista1);
imprimirLista(lista1);
System.out.print("\n");

Collections.sort(lista1);
imprimirLista(lista1);
System.out.print("\n");

excluiritensDuplicados(lista1);
imprimirLista(lista1);
System.out.print("\n");

imprimirListaReversa(lista1);

}

void imprimirLista(ArrayList<String> lista1){
    for(String elemento : lista1){
        System.out.println(elemento);
    }

}

void converterMaiusculo(ArrayList<String> lista1){
    for(int i = 0; i < lista1.size(); i++){
        lista1.set(i, lista1.get(i).toUpperCase());
    }
}

void excluiritensDuplicados(ArrayList<String> lista1){
    for(int i = 0; i < lista1.size(); i++){
        for(int j = i + 1; j < lista1.size(); j++){
            if(lista1.get(i).equals(lista1.get(j))){
                lista1.remove(j);
                j--;
            }
        }
    }
}

void imprimirListaReversa (ArrayList<String> lista1) {
    Collections.sort(lista1, Collections.reverseOrder());
    System.out.println(lista1);
}



