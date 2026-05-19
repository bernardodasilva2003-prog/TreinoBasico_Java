import java.util.Scanner;
public class TabuadaParImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       System.out.println("Digite um número inteiro");
        int numero = scanner.nextInt();
        for (int i = 0; i < 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        if (numero % 2 ==0) {
            System.out.println("O número é par");
        } else {
            System.out.println("O número é ímpar");


        }
    }
}
