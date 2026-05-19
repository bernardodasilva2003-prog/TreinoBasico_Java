import java.util.Scanner;
    public class CalculadoraSimples {
        public static void main(String args[]){
            Scanner cal = new Scanner(System.in);
                //solicitando os números para o usuário->Entrada
                System.out.println("Digite o primeiro número:");
                double num1= cal.nextDouble();
                System.out.println("Digite o segundo número: ");
                double num2= cal.nextDouble();
                //realizando as operações matemáticas->Processamento
                double soma = num1 + num2;
                double subtracao = num1 - num2;
                double multiplicacao=num1 * num2;
                double divisao = num1 / num2;
                // exibindo todos os resultados->Saída
                System.out.println("Soma: " + soma);
                System.out.println("Subtração: " + subtracao);
                System.out.println("Multiplicação: " + multiplicacao);
                System.out.println("Divisão: " + divisao);
        cal.close();
        }
    }
