class Quadrado {
    private boolean bomb = false;
    private boolean hasFlag = false;
    private boolean isHidden = true;
    private int bombsAround;

    // construtor e config inicial do jogo
    public boolean hasBomb() {
        return bomb;
    }
    public boolean setBomb() {
        if (!this.bomb) {
            this.bomb = true;
            return true;
        }
        return false;
    }

    public boolean hasFlag() {
        return hasFlag;
    }

    public boolean isHidden() {
        return isHidden;
    }

    public int bombsAround() {
        return bombsAround;
    }
    public void setBombsAround(int bombsAround) {
        this.bombsAround = bombsAround;
    }

    //colocar e tirar bandeira
    public boolean toggleFlag() {
        if (isHidden) {
            hasFlag = !hasFlag;
            isHidden = false;
            return true;
        }
        return false;
    }

    //revelar campo
    public void toggleField() {
        if (isHidden) {
            isHidden = false;
        } else {
            System.out.println("Não é possivel esconder o campo");
        }
    }
}