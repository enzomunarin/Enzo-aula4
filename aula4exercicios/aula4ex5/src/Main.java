import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        char opcao;
        double n1, n2, result;
        Scanner e= new Scanner(System.in);
        System.out.print("Digite primeiro número: ");
        n1 = e.nextInt();
        System.out.print("Digite segundo número:  ");
        n2 = e.nextInt();
        System.out.println("");

        System.out.println("M - média entre os números digitados ");
        System.out.println("S - diferença do maior pelo menor ");
        System.out.println("P - produto entre os números digitados  ");
        System.out.println("D - divisão do primeiro pelo segundo ");
        System.out.print("escolha uma das opções: ");
        opcao = e.next().charAt(0);

        switch (opcao){
            case 'M':
                result = (n1 + n2)/2;
                System.out.println("Média = " + result);
            break;

            case 'S':
                if (n1 > n2){
                    result = n1 - n2;
                }else{
                    result = n2-n1;
                }
                System.out.println("diferença = " + result);
            break;

            case 'P':
                result = n1 * n2;
                System.out.println("produto = " + result);
            break;

            case 'D':
                result = n1/n2;
                System.out.println("divisão = " + result);
            break;
        }
    }
}