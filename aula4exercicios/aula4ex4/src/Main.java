import java.util.Scanner;

//Enzo Munarin do Nascimento

public class Main {
    public static void main(String[] args) {

        double salario;
        char plano;

        Scanner e=new Scanner(System.in);
        System.out.print("Digite o salário do funcionário: ");
        salario = e.nextDouble();

        System.out.println("Digite o plano do funcionario A,B ou C: ");
        plano = e.next().charAt(0);

        switch (plano){
            case 'A':
                salario = salario + salario * 0.10;
                System.out.println("Novo Salário = " + salario);
            break;

            case 'B':
                salario = salario + salario * 0.15;
                System.out.println("Novo Salário = " + salario);
                break;

            case 'C':
                salario = salario + salario * 0.20;
                System.out.println("Novo Salário = " + salario);
                break;
        }
    }
}