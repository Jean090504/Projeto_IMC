import java.util.Scanner;
public class Imc {
    int peso;
    /*Altura inserida em cm.
    Exp: 174 cm é equivalente a 1,74m. */
    int altura;
    double imc;
    String nome;

    public void obterDados(){
        Scanner leitorInt = new Scanner(System.in);
        Scanner leitorString = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nome = leitorString.nextLine();

        System.out.print("Digite seu peso (kg): ");
        peso = leitorInt.nextInt();

        System.out.print("Digite sua altura (cm): ");
        altura = leitorInt.nextInt();

        exibirResultados();
    }

    public void calcularImc(){
        double alturaMetros = altura / 100.0;
        imc = peso / (alturaMetros * alturaMetros);

    }

    public void exibirResultados(){
        calcularImc();
        System.out.println("*****************************");
        System.out.println("NOME: " + nome);
        System.out.println("PESO: " + peso);
        System.out.println("ALTURA: " + altura);
        System.out.println("IMC do paciente: " + imc);
        System.out.println("*****************************");
    }

}
