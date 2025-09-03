package aula10;

public class Variaveis {

    public static void main(String[] args) {
        // convenção Java
        int idade = 28;
        String nome = "Luana";
        String nomeDoMeuCachorro = "Gaza";
        String ano2014 = "2014";
        
        /* aceito, mas não utilizado
        int _idade;
        int $idade;
        
        não é convenção Java
        String nome_do_meu_cachorro;
        String nomeDoMeucachorro;
        String NomeDoMeuCachorro; */

        System.out.println ("Idade = " + idade);
        System.out.println ("Nome = " + nome);
        System.out.println ("Nome do meu Cachorro = " + nomeDoMeuCachorro);
        System.out.println ("Ano = " + ano2014);

        /* má prática
        int a = 10;
        String b = "Luana"; */
    }
}
