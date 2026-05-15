import java.util.Scanner;

public class AreaTubo
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float raioExterno = 0;
        float raioInterno = 0;
        float altura = 0;

        System.out.printf("De o raio externo do tubo: ");
            raioExterno = ler.nextFloat();
        System.out.printf("De o raio interno do tubo: ");
            raioInterno = ler.nextFloat();
        System.out.printf("De a altura do tubo: ");
            altura = ler.nextFloat();

        float areaAneis = 2 * (float) (Math.PI * (raioExterno * raioExterno - raioInterno * raioInterno));
        float areaLateralExterna = 2 * (float) (Math.PI * raioExterno * altura);
        float areaLateralInterna = 2 * (float) (Math.PI * raioInterno * altura);
        float calculo = areaAneis + areaLateralExterna + areaLateralInterna;

        System.out.println("A area do tubo é: " + calculo);
    }
}
