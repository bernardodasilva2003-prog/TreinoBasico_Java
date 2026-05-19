import java.util.Scanner;
    public class AprovadoReprovado {
        public static void main(String args[]){
            Scanner desafio = new Scanner(System.in);
                    System.out.println("Digite seu nome completo:");
                //variável para receber o nome completo do usuário
                    String nomecompleto=desafio.nextLine();
                    System.out.println("Digite sua idade: ");
                //variável para receber a idade do usuário
                    int idade=desafio.nextInt();
                    System.out.println("Digite sua nota (0.0/10.0):");
                //variável para receber a nota do usuário
                    double nota=desafio.nextDouble();
                //condição para verificar se o usuário foi aprovado, está de recuperação ou reprovado
                    if (nota >= 7) {
                        System.out.println(nomecompleto + ",você foi aprovado com a nota " + nota);
                    } else if (nota >= 5 && nota <7) {
                        System.out.println(nomecompleto + ".você está de recuperação com a nota " + nota);
                    } else {
                        System.out.println(nomecompleto + ",você foi reprovado com a nota " + nota);
                    }
            desafio.close();
        }
    }
