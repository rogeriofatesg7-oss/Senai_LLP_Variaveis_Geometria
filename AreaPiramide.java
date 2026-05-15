import java.util.Scanner;

public class AreaPiramide
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float base = 0;
        float altura = 0;

        System.out.printf("De a base da piramide: ");
            base = ler.nextFloat();
        System.out.printf("De a altura da piramide: ");
            altura = ler.nextFloat();

        float areaBase = base * base;
        float areaLateral = 2 * base * altura;
        float calculo = areaBase + areaLateral;

        System.out.println("A area da piramide é: " + calculo);
    }
}
