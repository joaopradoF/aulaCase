package switchCase;

import java.util.Scanner;

public class BonusFuncionario {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double salario;
        int anos;

        System.out.print("Informe o salário: ");
        salario = ler.nextDouble();

        System.out.print("Informe os anos na empresa: ");
        anos = ler.nextInt();

        double bonus = salario * (anos <= 3 ? 0.05 : 0.07);

        double salarioFinal = salario + bonus;

        System.out.println("Bônus: " + bonus);
        System.out.println("Salário final: " + salarioFinal);

        ler.close();
    }
}