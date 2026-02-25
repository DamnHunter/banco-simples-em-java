import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double saldo = 2500;
        int opc = 0;
        double saque;
        double deposito;
        String text = """
                ____________________________________
                Olá! Bem vindo ao banco!
                Cliente: Felipe Cazaes.
                Tipo da Conta: Corrente.
                Saldo Atual: 2500
                ____________________________________
                """;
        Scanner leitura = new Scanner(System.in);
        String opcText = """
                ____________________________
                1 - Consultar Saldo.
                2 - Realizar Saque.
                3 - Receber Valor.
                4 - Sair.
                """;
        System.out.println(text);
        while(opc != 4){
            System.out.printf(opcText);
            opc = leitura.nextInt();
            switch (opc){
                case 1:
                    System.out.printf("O seu saldo atual é: " + saldo);
                    break;

                case 2:
                    System.out.println("Informe quanto quer sacar:");
                    saque = leitura.nextDouble();
                    if (saldo < saque){
                        System.out.println("Não há saldo o suficiente!");
                        break;
                    } else {
                        saldo = saldo - saque;
                        break;
                    }


                case 3:
                    System.out.println("Informe quanto você quer receber");
                    deposito = leitura.nextDouble();
                    saldo = saldo + deposito;
                    break;
            }


        }
    }
}