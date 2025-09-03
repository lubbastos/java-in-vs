package aula11;

public class Piadinha {
    public static void main(String[] args) {
        int Oct31 = 031;
        int Dec25 = 25;
        System.out.println(Oct31 == Dec25);
        //Em Java, números que começam com 0 são interpretados como octais (basee 8). Portanto, 031 em octal é igual a 3*8^1 + 1*8^0 = 24 + 1 = 25 em decimal.
        //31 de outubro é igual a 25 de dezembro LOL
    }
}
