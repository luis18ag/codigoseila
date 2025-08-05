import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner globo = new Scanner(System.in);
        int escolha;
        do{
            System.out.println("Bem vindo ao sistema televisivo");
            System.out.println("Escolha uma categoria: ");
            System.out.println("[1] Filme Infantil.");
            System.out.println("[2] Novela.");
            System.out.println("[3] Jornal Nacional.");
            System.out.println("[4] Sair.");
            escolha = globo.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("Meu Malvado Favorito 3");
                    System.out.println("Balthazar Bratt, ex-ator mirim e astro de TV,");
                    System.out.println(" foi um típico malvado bem-sucedido nos anos 1980 e agora está de volta à ativa.");
                    System.out.println(" Ele aterroriza a vida de Gru, Agnes, Margo, Edith, Dr. Nefario e os atrapalhados Minions.");
                    System.out.println(" Em meio a tudo isso, Gru também encontra o seu irmão gêmeo, Drew.");
                    break;
                case 2:
                    System.out.println("Vale Tudo");
                    System.out.println("Vale Tudo (1988) é uma novela que explora a busca pelo poder e os limites da moralidade.");
                    System.out.println(" A trama segue a história de Raquel, uma mulher honesta que se vê envolvida em um mundo corrupto,");
                    System.out.println(" e sua filha Maria de Fátima, disposta a fazer qualquer coisa para alcançar o sucesso. ");
                    System.out.println("Em meio a intrigas, traições e conflitos,");
                    System.out.println(" a novela questiona até onde a ambição pode levar e o que realmente vale a pena na vida.");
                    break;
                case 3:
                    System.out.println("Jornal Nacional");
                    System.out.println("O Jornal Nacional é o principal telejornal da TV Globo, exibido diariamente em rede nacional.");
                    System.out.println(" Apresenta as principais notícias do Brasil e do mundo, com cobertura ampla de política,");
                    System.out.println(" economia, saúde, meio ambiente, cultura e esportes, mantendo o público informado com credibilidade e agilidade.");
                    break;
            }

        }while (escolha != 4);



    }
}