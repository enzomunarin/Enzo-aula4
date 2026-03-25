import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner e= new Scanner(System.in);

        int codigo, quantidade;
        String produto ;
        double preco, total;

        System.out.print("Digite o código do produto: ");
        codigo = e.nextInt();

        System.out.print("Digite a quantidade: ");
        quantidade = e.nextInt();

        switch (codigo) {
            case 100:
                produto = "Cachorro Quente";
                preco = 1.20;
                break;
            case 101:
                produto = "Bauru Simples";
                preco = 1.30;
                break;
            case 102:
                produto = "Bauru com ovo";
                preco = 1.50;
                break;
            case 103:
                produto = "Hambúrguer";
                preco = 1.20;
                break;
            case 104:
                produto = "Cheeseburguer";
                preco = 1.30;
                break;
            case 105:
                produto = "Refrigerante";
                preco = 1.00;
                break;
            default:
                System.out.println("Código inválido!");
                return;
        }

        total = preco * quantidade;

        System.out.println("Produto: " + produto);
        System.out.printf("Valor a pagar: R$ %.2f\n", total);
    }
}