
import java.lang.Math;
import java.util.Scanner;

public class Dados{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        //RECEBE O NÚMERO DE DADOS QUE VÃO SER LANÇADOS

        System.out.println("Quantos dados você quer jogar?");
        System.out.print("(Aperte ENTER se for 1) : ");
        String entrada = ler.nextLine();

        int dados;

        if (entrada.isEmpty()){
            dados = 1;

        } else {
            dados = Integer.parseInt(entrada);
        }

        //

        int maximo = 6;
        int minimo = 1;

        //REPETE DE ACORDO COM O NUMERO DE DADOS

        for (int i = 1; i <= dados; i++) {

            int numero = (int) (Math.random() * maximo) + minimo;
            System.out.println(numero);

            switch (numero) {
                case 1:
                    System.out.println("+-------+");
                    System.out.println("|       |");
                    System.out.println("|   *   |");
                    System.out.println("|       |");
                    System.out.println("+-------+");
                    break;

                case 2:
                    System.out.println("+--------+");
                    System.out.println("| *      |");
                    System.out.println("|        |");
                    System.out.println("|      * |");
                    System.out.println("+--------+");
                    break;

                case 3:
                    System.out.println("+--------+");
                    System.out.println("|  *     |");
                    System.out.println("|    *   |");
                    System.out.println("|      * |");
                    System.out.println("+--------+");
                    break;

                case 4:
                    System.out.println("+---------+");
                    System.out.println("| *     * |");
                    System.out.println("|         |");
                    System.out.println("| *     * |");
                    System.out.println("+---------+");
                    break;

                case 5:
                    System.out.println("+---------+");
                    System.out.println("| *     * |");
                    System.out.println("|    *    |");
                    System.out.println("| *     * |");
                    System.out.println("+---------+");
                    break;

                case 6:
                    System.out.println("+---------+");
                    System.out.println("| *     * |");
                    System.out.println("| *     * |");
                    System.out.println("| *     * |");
                    System.out.println("+---------+");
                    break;
            }
        }//

    }
}