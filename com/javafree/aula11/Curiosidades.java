package aula11;
public class Curiosidades {
    public static void main(String[] args) {
        int var1 = 2147483647;
        long var2 = 100;

        System.out.println(var1 + var2);

        //2147483647 é o maximo de um valor inteiro, nao importa qual o valor a ser somado, ele funciona como uma roleta, ou seja, volta para o valor minimo que é -2147483648 e continua a contagem a partir dai.
    }
}