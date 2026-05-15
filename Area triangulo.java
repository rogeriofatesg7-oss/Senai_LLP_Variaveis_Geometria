import java.util.Scanner;

public class HelloWorldPrime
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float base = 0;
        float altura = 0;
        
        System.out.printf("De a base do triangulo: ");
            base = ler.nextFloat();
        System.out.printf("De a altura do triangulo: ");
            altura = ler.nextFloat();
        
        float calculo = (base * altura) / 2;
        System.out.println("A area do triangulo é: " + calculo);
    }
}
