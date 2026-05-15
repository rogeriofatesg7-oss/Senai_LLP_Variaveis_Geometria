import java.util.Scanner;

public class AreaCirculo
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float raio = 0;

        System.out.printf("De o raio do circulo: ");
            raio = ler.nextFloat();

        float calculo = (float) (Math.PI * raio * raio);
        System.out.println("A area do circulo é: " + calculo);
    }
}
