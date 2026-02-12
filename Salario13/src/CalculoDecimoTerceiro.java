import java.util.Scanner;
public class CalculoDecimoTerceiro {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       
       // Entrada de dados

        System.out.println("-----------Calculadora de Decimo terceiro----------");
        System.out.println("Digite o valor bruto do seu salario mensal: R$");
        double salariobruto = scanner.nextDouble();

        System.out.println("Digite a quantidade de meses trabalhados no ano (1 a 12): ");
        int mesestrabalhados = scanner.nextInt();

        // Validacao dos meses 

        if (mesestrabalhados < 1 || mesestrabalhados > 12) {
            System.out.println("Numero de meses invalidos. O valor tem que ser de 1 a 12!"); 
            return;     
        }

        System.out.println("Digite o numero de dependentes: ");
        int numerodependentes = scanner.nextInt();

        // Parte 02: Calculos-01

        // Decimo terceiro bruto
        double decimoterceirobruto = (salariobruto / 12) * mesestrabalhados;
        
        // Primeira parcela
        double primeiraparcela = decimoterceirobruto /2;

        // Calculos-02

        double descontoINSS = 0;

        if (decimoterceirobruto <= 1518) {
            descontoINSS = decimoterceirobruto * 0.075;
        }else if (decimoterceirobruto >=2793.88 ) {
            descontoINSS = (decimoterceirobruto * 0.09) - 22.77;
        }else if(decimoterceirobruto >=  4190.83){
            descontoINSS = (decimoterceirobruto * 0.12) - 106.59;
        }else if(decimoterceirobruto <= 8157.41){
            descontoINSS = (decimoterceirobruto * 0.14) - 190.40;
        }else {
            descontoINSS = decimoterceirobruto - 1142.03;
        }



        double deducaopordependente =  273.23;
        double baseCalculoIRRF = (numerodependentes *  deducaopordependente) - decimoterceirobruto - descontoINSS;

        // Parte 04: calculo de IRRF

        double descontoIRRF = 0;

        if (baseCalculoIRRF <= 2259.20 ) {
            descontoIRRF = 0; 
        }else if (baseCalculoIRRF >= 2259.21 && baseCalculoIRRF <= 2826.65){
            descontoIRRF = (baseCalculoIRRF * 0.075) - 169.44;
        }else if(baseCalculoIRRF >= 2826.66 && baseCalculoIRRF <= 3751.05){
            descontoIRRF = (baseCalculoIRRF * 0.15) - 381.44;
        }else if(baseCalculoIRRF >= 3751.45 && baseCalculoIRRF <= 4664.68){
            descontoIRRF = (baseCalculoIRRF * 0.225) - 662.77;
        }else{
            descontoIRRF = (baseCalculoIRRF * 0.275) - 896.00;
        }
          
        double segundaParcela =  - primeiraparcela - descontoINSS - descontoIRRF;

        // Exibir resultados

        System.out.println(" --- Relatorio de calculo do 13 Salario");
        System.out.printf("Salario Bruto Base: R$ %.2f\n " + salariobruto);
        System.out.printf("Meses trabalhados: R$ %.2f\n " + mesestrabalhados);
        System.out.print("---------------------------------------------");
        System.out.printf("Valor bruto do 13 Salario: %2.f\n " + decimoterceirobruto);
        System.out.print("---------------------------------------------");
        System.out.printf("Adiantamento da primeira parcela: R$ %.2f\n" + primeiraparcela);
        System.out.println("---Descontos da Segunda Parcela---");
        System.out.printf("INSS: R$ %.2f\n" + descontoINSS);
        System.out.printf("IRRF: R$ %.2f\n" + descontoIRRF);
        System.out.print("---------------------------------------------");
        System.out.printf("Valor Liquido da segunda parcela: R$ %.2f\n"+ segundaParcela);
        System.out.println("======================================================");

        double totalLiquido = primeiraparcela + segundaParcela;
        System.out.print("Total liquido a receber (1 e 2):  R$ %.2f\n" + totalLiquido); 

        scanner.close();
    }
}