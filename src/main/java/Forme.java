
public enum Forme {
    CARRE(1, new char[][]{
        {'X'}
    },false),
    CUBE(4, new char[][]{
        {'X', 'X'},
        {'X', 'X'}
    },false),
    BARRE(2, new char[][]{
        {'X', 'O'},
        {'.', '.'}
    },true),
    COIN(3, new char[][]{
        {'O', 'X'},
        {'X', '.'}
    },true),
    L(4, new char[][]{
        {'X', '.', '.'},
        {'O', '.', '.'},
        {'X', 'X', '.'}
    },true),
    GRANDCOIN (5, new char[][]{
        {'X', '.', '.'},
        {'X', '.', '.'},
        {'O', 'X', 'X'}
    },true),
    LR(4, new char[][]{
        {'.', '.', 'X'},
        {'.', '.', 'O'},
        {'.', 'X', 'X'}
    },true),
    T(4, new char[][]{
        {'.', 'X', '.'},
        {'X', 'O', 'X'},
        {'.', '.', '.'}
    },true),
    I(4, new char[][]{
        {'X', 'X', 'O', 'X'},
        {'.', '.', '.', '.'},
        {'.', '.', '.', '.'},
        {'.', '.', '.', '.'}
    },true),
    S(4, new char[][]{
        {'.', 'X', 'X'},
        {'X', 'O', '.'},
        {'.', '.', '.'}
    },true),
    Z(4, new char[][]{
        {'X', 'X', '.'},
        {'.', 'O', 'X'},
        {'.', '.', '.'}
    },true),
    X(5, new char[][]{
        {'.', 'X', '.'},
        {'X', 'X', 'X'},
        {'.', 'X', '.'}
    },false),
    C(5, new char[][]{
        {'X', 'X', '.'},
        {'O', '.', '.'},
        {'X', 'X', '.'}
    },true);
    
    
    private int taille;
    private char[][] formeType;
    private boolean isRotable;

    private Forme(int n, char[][] type, boolean rot){
        this.taille=n; //nb de cases composants la forme (ex: L=4 cases)
        this.formeType=type; //tableau de string representant la forme
        this.isRotable=rot; //indique si la forme peut etre tournée
    }

    public int getTaille(){
        return this.taille;
    }
    public char[][] getFormeType(){
        return this.formeType;
    }

    public boolean getIsRotable(){
        return this.isRotable;
    }
}
