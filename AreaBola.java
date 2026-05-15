import java.util.Scanner;

public class AreaBola
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float raio = 0;

        System.out.printf("De o raio da bola: ");
            raio = ler.nextFloat();

        float calculo = 4 * (float) (Math.PI * raio * raio);
        System.out.println("A area da bola é: " + calculo);
    }
}
