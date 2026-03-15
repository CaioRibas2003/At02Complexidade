import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        //Parte Ex01
        System.out.println("Exercício 01");

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero de 0 a 10 e eu vou ver se o encontro!: ");

        Ex01 ex01 =  new Ex01();
        ex01.preencherVetor10(ex01.vetor01);
        ex01.buscaLinear(ex01.vetor01 ,input.nextInt());
        System.out.println();
        //Final parte Ex01

        //Parte Ex02
        System.out.println("Exercício 02");

        System.out.println("Vou preencher 3 vetores com números de 0 a 100");
        System.out.println();

        System.out.println("Para o primeiro vetor me diga um número e tentarei encontrar ele:");
        Ex02 ex02 =  new Ex02();
        ex02.preencherVetor100(ex02.vetor0201);
        ex02.buscaLinear(ex02.vetor0201 ,input.nextInt());

        System.out.println();
        System.out.println("Para o segundo vetor me diga outro número:");
        ex02.preencherVetor100(ex02.vetor0202);
        ex02.buscaLinear(ex02.vetor0202 ,input.nextInt());

        System.out.println();
        System.out.println("Um último número para finalizar:");
        ex02.preencherVetor100(ex02.vetor0203);
        ex02.buscaLinear(ex02.vetor0203 ,input.nextInt());
        System.out.println();
        //Final parte Ex02

        //Parte 03
        System.out.println("Exercício 03");
        System.out.println("Vamos brincar de loteria, digite 06 numero e veremos quantos dos 6 você acertou");
        System.out.println("Números entre 1 e 60");

        Ex03 loteria =   new Ex03();
        loteria.preencherVetor60(loteria.loteria);

        Ex03 aposta = new Ex03();

        for (int i = 0; i < aposta.aposta.length; i++) {

            System.out.println("digite o " + (i+1) + "º numero:");
            aposta.aposta[i] = input.nextInt();
        }

        int nAcertos = 0;
        for (int i = 0; i < aposta.aposta.length; i++) {
            for (int j = 0; j < loteria.loteria.length; j++) {

                if (aposta.aposta[i] == loteria.loteria[j]) {

                    nAcertos++;
                    System.out.println("Acertou, o número " + loteria.loteria[j]);
                    break;
                }
            }
        }
        if (nAcertos == 0) {
            System.out.println("Não acertou nenhum número!");
        }
    }
}