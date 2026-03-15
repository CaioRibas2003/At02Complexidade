import java.util.Random;

public class Vetores {

    Random random = new Random();

    public void preencherVetor10(int[] vetor) {

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(11);
        }
    }

    public void preencherVetor100(int[] vetor) {

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(101);
        }
    }

    public void preencherVetor60(int[] vetor) {

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(61);
        }
    }

    public void buscaLinear(int[] vetor, int numero){

        boolean encontrado = false;

        for (int i = 0; i < vetor.length; i++){
            if (vetor[i] == numero){
                System.out.println("Número achado na posição: " + i );
                System.out.println("Foram feitas " + (i + 1) + " comparações");

                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Número não encontrado!");
            System.out.println("Foram feitas " + vetor.length + " comparações");
        }
    }
}