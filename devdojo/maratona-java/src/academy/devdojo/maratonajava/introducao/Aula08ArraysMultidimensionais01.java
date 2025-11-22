package academy.devdojo.maratonajava.introducao;

public class Aula08ArraysMultidimensionais01 {
    public static void main(String[] args) {
        // arrays de arrays - arrays linkados

        // 1,2,3,4,5 meses
        // 31,28,31,30 dias do mes

        int[][] dias = new int[3][3];

        /**
         * COLUNA
         * {27, 28, 29} LINHA
         * {31, 32, 33}
         * {34, 35, 36}
         */

        dias[0][0] = 27;
        dias[0][1] = 28;
        dias[0][2] = 29;

        dias[1][0] = 31;
        dias[1][1] = 32;
        dias[1][2] = 33;

        dias[2][0] = 34;
        dias[2][1] = 35;
        dias[2][2] = 36;


        for(int i = 0; i< dias.length; i++ ){  // percorre a linha
            for (int j = 0; j < dias[i].length; j++){ // percorre a coluna
                System.out.println(dias[i][j]);
            }
        }


        System.out.println();
        System.out.println();

        for(int[] arraybase : dias){
            for (int num: arraybase){
                System.out.println(num);
            }
        }

    }
}
