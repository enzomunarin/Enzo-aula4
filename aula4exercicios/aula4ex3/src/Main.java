import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner e=new Scanner(System.in);
        System.out.println("M - Matutino");
        System.out.println("V - Vespertino");
        System.out.println("N - Noturno");
        System.out.print("Digite a letra do período em que você estuda: ");
        char periodo = e.next().charAt(0);

        switch (periodo){
            case 'M':
                System.out.println("Bom dia");
            break;
            case 'V':
                System.out.println("Boa Tarde");
            break;
            case 'N':
                System.out.println("Boa Noite");
            break;
        }
    }
}