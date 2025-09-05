import java.util.Random;
class Tabuleiro {
    private final int columns;
    private final int lines;
    private final int numBombs;
    private int bombsRemaining;
    private final Quadrado[][] board;

    //Construtor do tabuleiro
    public Tabuleiro(int lines, int columns, int numBombs){
        this.columns = columns;
        this.lines = lines;
        this.numBombs = numBombs;
        this.bombsRemaining = numBombs;
        this.board = new Quadrado[columns][lines];

        setField();
        setBombs();
        setNumbers();
        showField();
    }

    public int getBombsRemaining() {
        return bombsRemaining;
    }

    public void toggleFlag(int line, int column) {
        line = line - 1;
        column = column- 1;
        boolean flagged = board[line][column].toggleFlag();
        if (flagged && board[line][column].hasBomb()){
            bombsRemaining--;
        } else if(!flagged && board[line][column].hasBomb()){
            bombsRemaining++;
        }
    }

    public boolean squareIsSafe(int line, int column) {
        line = line - 1;
        column = column - 1;

        // Checagem de limites para a chamada inicial
        if (line < 0 || line >= lines || column < 0 || column >= columns) {
            return true; // Fora do tabuleiro, para a recursão
        }

        // Se o campo já foi revelado ou tem bandeira, não faz nada
        if (!board[line][column].isHidden() || board[line][column].hasFlag()){
            return true;
        }

        if (!board[line][column].hasBomb()) {
            board[line][column].toggleField(); // Revela o campo atual

            // Se o campo atual não tem bombas ao redor, revela os vizinhos
            if (board[line][column].bombsAround() == 0) {
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        // Evita chamar recursivamente o próprio campo
                        if (i == 0 && j == 0) {
                            continue;
                        }
                        int neighborLine = line + i;
                        int neighborColumn = column + j;

                        // Checagem de limites para a chamada recursiva
                        if (neighborLine >= 0 && neighborLine < lines && neighborColumn >= 0 && neighborColumn < columns) {
                            squareIsSafe(neighborLine + 1, neighborColumn + 1);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    // Função para mostrar o tabuleiro
    public void showField() {
        System.out.print(" ");
        for (int i = 0; i < columns; i++) {
            System.out.print(" " + (i+1));
        }
        System.out.println();
        for (int i = 0; i < lines; i++) {
            System.out.print((i+1) + " ");
            for (int j = 0; j < columns; j++){
                if (board[i][j].hasFlag()) {
                    System.out.print("F|");
                } else if (board[i][j].isHidden()) {
                    System.out.print("#|");
                } else {
                    if (board[i][j].bombsAround() > 0) {
                        System.out.print( board[i][j].bombsAround() + "|");
                    } else {
                        System.out.print(" |");
                    }
                }
            }
            System.out.println();
        }
    }

    // função para revelar o tabuleiro no final do jogo
    public void revealField() {
        System.out.print(" ");
        for (int i = 0; i < columns; i++) {
            System.out.print(" " + (i+1));
        }
        System.out.println();
        for (int i = 0; i < lines; i++) {
            System.out.print((i+1) + " ");
            for (int j = 0; j < lines; j++) {
                if (board[i][j].hasFlag()) {
                    System.out.print("F|");
                } else if (board[i][j].hasBomb()) {
                    System.out.print("*|");
                } else {
                    if (board[i][j].bombsAround() > 0) {
                        System.out.print( board[i][j].bombsAround() + "|");
                    } else {
                        System.out.print(" |");
                    }
                }
            }
            System.out.println();
        }
    }

    // criando o campo minado
    private void setField() {
        for (int i = 0; i < lines; i++) {
            for (int j = 0 ; j < columns; j++) {
                board[i][j] = new Quadrado();
            }
        }
    }

    // alocando as bombas aleatóriamente
    private void setBombs() {
        Random random = new Random();
        int bombsInGame = 0;
        while (bombsInGame < numBombs) {
            int line = random.nextInt(lines);
            int column = random.nextInt(columns);

            boolean bombSet = board[line][column].setBomb();
            if (bombSet) {
                bombsInGame++;
            }
        }
    }

    //contando o numero de bombas em volta do quadrado
    private void setNumbers() {
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < columns; j++) {
                int bombCount = 0;
                for (int squareLine = -1; squareLine <= 1; squareLine++) {
                    for (int squareColumn = -1; squareColumn <= 1; squareColumn++) {
                        int neighbourSquareLine = i + squareLine;
                        int neighbourSquareColumn = j + squareColumn;

                        if (neighbourSquareLine >= 0 && neighbourSquareLine < lines) {
                            if (neighbourSquareColumn >= 0 && neighbourSquareColumn < columns) {
                                if(board[neighbourSquareLine][neighbourSquareColumn].hasBomb()) {
                                    bombCount++;
                                }
                            }
                        }
                    }
                }
                board[i][j].setBombsAround(bombCount);
            }
        }
    }
}