import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Scanner quantPastel = new Scanner(System.in);
        Scanner valorPastel = new Scanner(System.in);
        double valor;
        int quantidade;
        String nome;
        String sabor;
        System.out.println("Entre com seu nome?");
        nome = teclado.nextLine();
        System.out.println("Qual o sabor do seu pastel");
        sabor = teclado.nextLine();
        System.out.println("Quantos pasteis desse sabor voce vai querer?");
        quantidade = quantPastel.nextInt();
        System.out.println("Qual o valor do pastel?");
        valor = valorPastel.nextDouble();
        System.out.println("Seu pedido \n" + nome+ " "+ quantidade + " pastéis de  " +sabor  + "\n" + quantidade * valor);


    }
}
