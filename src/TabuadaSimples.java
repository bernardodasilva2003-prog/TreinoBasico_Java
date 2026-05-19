public class TabuadaSimples {
    public static void main(String[] args) {
// Imprime a tabuada de 1 a 10.
        for (int i=1; i<=10; i++){
// Imprime a tabuada do número i.
// O loop interno percorre os números de 1 a 10 e imprime a multiplicação de i por j. O i chega no 1 e fica parado enquanto o j vai de 1 a 10. Aí o i avança pro 2 e o j começa tudo de novo do 1. E assim por diante até o i chegar no 10.
            for (int j=1; j<=10; j++){
                System.out.println(i + " x " + j + " = " + (i * j));
            }
        }
    }
}
