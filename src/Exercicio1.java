// lista de exercicios Estrutura de Dados

// 1) somatoria de cada uma das linhas da matriz

void main() {
    int[][] matriz = new int[7][5];
    for(int i = 1; i < 7; i++){
        int soma = 0;
        for(int j = 0; j < 5; j++){
            matriz[i][j] = (int)(Math.random()*100) +1;
            soma += matriz[i][j];
            System.out.print(matriz[i][j] + " ");
        }

        System.out.println("soma = " + soma);
    }
}






