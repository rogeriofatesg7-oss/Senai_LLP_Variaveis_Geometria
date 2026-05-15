import java.util.Scanner;

public class HelloWorldPrime
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        int base = 0;
        int altura = 0;
        
        System.out.printf("De a base do retangulo: ");
            base = ler.nextInt();
        System.out.printf("De a altura do retangulo: ");
            altura = ler.nextInt();
        
        int calculo = base * altura;

        System.out.println("A area do retangulo é: " + calculo);
    }
}
