//----------------------------------------------------------------------------
// Implement your solution into row(), column() and solveRecursive(...).
// The rest of the file is helper code and an example use case.
//----------------------------------------------------------------------------

//----------------------------------------------------------------------------
// Given class definition
//----------------------------------------------------------------------------
public class Sudoku {
    private int[][] state;

    public Sudoku(){
        state = new int[9][9];
    }

    // ----------------------------------------------------------------------------
    // Example usage
    // ----------------------------------------------------------------------------
    public static void main(String[] args) {
        Sudoku s = new Sudoku();
        s.state[0] = new int[] { 0, 0, 0, 2, 6, 0, 7, 0, 1 };
        s.state[1] = new int[] { 6, 8, 0, 0, 7, 0, 0, 9, 0 };
        s.state[2] = new int[] { 1, 9, 0, 0, 0, 4, 5, 0, 0 };

        s.state[3] = new int[] { 8, 2, 0, 1, 0, 0, 0, 4, 0 };
        s.state[4] = new int[] { 0, 0, 4, 6, 0, 2, 9, 0, 0 };
        s.state[5] = new int[] { 0, 5, 0, 0, 0, 3, 0, 2, 8 };

        s.state[6] = new int[] { 0, 0, 9, 3, 0, 0, 0, 7, 4 };
        s.state[7] = new int[] { 0, 4, 0, 0, 5, 0, 0, 3, 6 };
        s.state[8] = new int[] { 7, 0, 3, 0, 1, 8, 0, 0, 0 };

        s.print();

        System.out.println("Start solve attempt");
        s.solveRecursive(0);

        s.print();

        System.out.println("Found Solution: " + s.checkSolution());
    }


    //----------------------------------------------------------------------------
    // TODO: implement row(), column() and solveRecursive(...)
    //----------------------------------------------------------------------------

    // Subtask a)
    static int row(int index) {
        int r = index / 9;
        // TODO a) replace the line with your solution
        return r;

    }
    // Subtask a)
    static int column(int index) {
        int c = index - (9 * row(index));
        // TODO a) replace the line with your solution
        return c;
    }

    // Subtask b)
    public boolean solveRecursive(int index) {
        if (index == 81) {
            return true;
        }
        if(state[row(index)][column(index)] != 0) {
            if(solveRecursive(index + 1)) {
                return true;
            }
        }
        for (int i = 1; i <= 9; i++) {
            state[row(index)][column(index)] = i;
            if (checkValid()) {
                if (solveRecursive(index + 1)) {
                    return true;
                }
            }
            state[row(index)][column(index)] = 0;
        }

        // TODO b) replace the line with your solution
        return false;

    } // End of solveRecursive(int index)

    //----------------------------------------------------------------------------
    // Given helper functions
    //----------------------------------------------------------------------------

    // returns true if state is valid, i.e., no contradictions can be found in the current state
    private boolean checkValid(){
        // ...
        return checkRows() && checkCols() && checkQuads();
    }

    // returns true, if state is full, i.e., every digit is in [1:9]
    private boolean checkFull(){
        // ...
        for(int[] r : state){
            for(int e : r){
                if(e == 0){
                    return false;
                }
            }
        }
        return true;
    }

    //----------------------------------------------------------------------------
    // Additional helper functions (for printing, not part of the task or its description)
    //----------------------------------------------------------------------------

    private boolean checkRows(){
        for(int r = 0; r < 9; ++r){
            boolean[] numbersUsed = new boolean[9];
            for(int c = 0; c<9; ++c){
                int n = state[r][c];
                if(n==0) continue;
                if (numbersUsed[n-1]){ // number already used in this row
                    return false;
                }
                numbersUsed[n-1] = true;
            }
        }
        return true;
    }

    private boolean checkCols(){
        for(int c = 0; c < 9; ++c){
            boolean[] numbersUsed = new boolean[9];
            for(int r = 0; r<9; ++r){
                int n = state[r][c];
                if(n==0) continue;
                if (numbersUsed[n-1]){ // number already used in this row
                    return false;
                }
                numbersUsed[n-1] = true;
            }
        }
        return true;
    }

    private boolean checkQuads(){
        for(int rowO = 0; rowO<3;++rowO){
            for(int colO = 0; colO<3;++colO){

                boolean[] numbersUsed = new boolean[9];

                for(int rowI = 0; rowI<3;++rowI){
                    for(int colI = 0; colI<3;++colI){
                        int row = rowO * 3 + rowI;
                        int col = colO * 3 + colI;

                        int n = state[row][col];
                        if(n==0) continue;
                        if (numbersUsed[n-1]){ // number already used in this row
                            return false;
                        }
                        numbersUsed[n-1] = true;
                    }
                }
            }
        }
        return true;
    }

    private boolean checkSolution(){
        return checkValid() && checkFull();
    }

    private void print(){
        System.out.println("+---+---+---+");
        for(int rowO = 0; rowO<3;++rowO){
            for(int rowI = 0; rowI<3;++rowI){
                System.out.print("|");
                for(int colO = 0; colO<3;++colO){
                    for(int colI = 0; colI<3;++colI){
                        int row = rowO * 3 + rowI;
                        int col = colO * 3 + colI;
                        System.out.print(state[row][col]);
                    }
                    System.out.print("|");
                }
                System.out.println();
            }
            System.out.println("+---+---+---+");
        }
    }
} // End of class Sudoku
