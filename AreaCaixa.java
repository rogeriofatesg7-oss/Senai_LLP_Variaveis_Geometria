import java.util.Scanner;

public class AreaCaixa
{
    public static void main (String [] args)
    {
        Scanner ler = new Scanner(System.in);
        float comprimento = 0;
        float largura = 0;
        float altura = 0;

        System.out.printf("De o comprimento da caixa: ");
            comprimento = ler.nextFloat();
        System.out.printf("De a largura da caixa: ");
            largura = ler.nextFloat();
        System.out.printf("De a altura da caixa: ");
            altura = ler.nextFloat();

        float calculo = 2 * (comprimento*largura + comprimento*altura + largura*altura);
        System.out.println("A area da caixa é: " + calculo);
    }
}
