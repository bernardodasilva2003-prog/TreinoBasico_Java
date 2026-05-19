import java.util.Scanner;
public class MostraOmaiorNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o número 1: ");
        int primeiro = sc.nextInt();
        int maior = primeiro;
        int menor = primeiro;
        // Usamos o primeiro número como ponto de partida para maior e menor.
        for (int i = 2; i <= 5; i++) {
            // O for começa no 2 porque o número 1 já foi lido antes.
            // Vai até 5 porque queremos ler 5 números no total.
            System.out.println("Digite o número " + i + ": ");
            int num = sc.nextInt();
            // A cada volta do for, pedimos um novo número e guardamos em "num".
            if (num > maior) {
                maior = num;
            }
            // Se o número digitado for maior que o atual maior, ele passa a ser o novo maior.
            if (num < menor) {
                menor = num;
            }
            // Se o número digitado for menor que o atual menor, ele passa a ser o novo menor.
        }
        System.out.println("O maior número digitado foi: " + maior);
        System.out.println("O menor número digitado foi: " + menor);
        // Após o for terminar, exibimos o maior e o menor encontrados entre os 5 números.
    }
}
