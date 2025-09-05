import java.util.Scanner;
public class CampoMinado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Campo Minado");
        int lines = 0;
        int columns = 0;
        int bombs = 0;

        System.out.println("Niveis: ");
        System.out.println("Fácil - Digite 1");
        System.out.println("Médio - Digite 2");
        System.out.println("Dificil: - digite 3");
        System.out.print("> ");
        int opcao = sc.nextInt();

        System.out.println("Gerando campo minado...");
        switch (opcao) {
            case 1: {
                lines = 5;
                columns = 5;
                bombs = 5;
                break;
            }
            case 2: {
                lines = 9;
                columns = 9;
                bombs = 18;
                break;            }
            case 3: {
                lines = 9;
                columns = 9;
                bombs = 40;
                break;
            }
            default: { System.out.println("Opção inválida");}
        }


        Tabuleiro tabuleiro = new Tabuleiro(lines, columns, bombs);

        boolean gameOver = false;
        System.out.println("bombas restantes: " + tabuleiro.getBombsRemaining());
        while (!gameOver) {
            System.out.println("Ações:\n F = Colocar/tirar bandeira\n P = Pisar no campo");
            System.out.print("Digite as coordenadas (Linha Coluna Ação): ");
            int line = -1;
            int column = -1;
            char action;
            // coordenada X
            line = sc.nextInt();

            //coordenada Y
            column = sc.nextInt();

            //Ação F ou P
            action = sc.next().charAt(0);

            if (action == 'P' || action == 'p') {
                System.out.println("Ação: Pisar no campo.");
                if (tabuleiro.squareIsSafe(line, column)) {
                    tabuleiro.showField();
                } else {
                    System.out.println("Você pisou em uma bomba.");
                    tabuleiro.revealField();
                    gameOver = true;
                }
            } else if (action == 'F' || action == 'f') {
                System.out.println("Ação: Colocar/Remover bandeira.");
                tabuleiro.toggleFlag(line, column);
                tabuleiro.showField();
            } else {
                System.out.println("Ação '" + action + "' é inválida. Use 'P' ou 'F'.");
            }
            if (tabuleiro.getBombsRemaining() <= 0) {
                System.out.println("Você encontrou todas as bombas!");
                gameOver = true;
            } else {
                System.out.println("bombas restantes: " + tabuleiro.getBombsRemaining());
            }
        }
        sc.close();
    }
}
