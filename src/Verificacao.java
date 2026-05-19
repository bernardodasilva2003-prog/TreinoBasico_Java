import java.util.Scanner;
    public class Verificacao {
        public static void main(String args[]){
            Scanner name = new Scanner(System.in);
            //Entrada de dados
                System.out.println("Digite seu nome:");
                String nome = name.nextLine();
                System.out.println("Digite sua idade:");
                int idade = name.nextInt();
             //processamento de dados e saida de dados
             //if(nome.equals("Bernardo") && idade == 18) -> comparação de string e comparação de inteiro
             //equals é um método utilizado para comparar o conteúdo de strings, enquanto o operador == compara as referências de objetos.
                if(nome.equals("Bernardo") && idade >= 18){
                    System.out.println("Vip");
                } else {
                    System.out.println("Usuário comum");
                }
            name.close();
        }
    }
