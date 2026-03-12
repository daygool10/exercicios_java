// 2) encontrar o maior elemento e sua respectiva posição
void main() {
        int[][] matriz = new int[4][3];
        int maior;
        int linhaMaior = 0;
        int colunaMaior = 0;

        maior = 0;

        for(int i = 0 ; i < matriz.length; i++){
            for(int j = 0; j  < matriz[i].length; j++){

                matriz[i][j] = (int)(Math.random()*100) +1;
                if(i == 0 &&  j == 0){
                    maior = matriz[i][j];
                }

                if(matriz[i][j] > maior){
                    maior = matriz[i][j];
                    linhaMaior = i;
                    colunaMaior = j;
                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nMaior numero: " + maior);
        System.out.println("posicao: linha: " + linhaMaior + ", coluna: " + colunaMaior);


}