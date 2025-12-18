public class Exercicio9 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};
        int soma = 0;

        for (int numero : numeros) {
            System.out.println(numero);
            soma += numero;
        }

        System.out.println("Soma: " + soma);
    }
}
