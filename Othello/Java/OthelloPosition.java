
import java.util.*;

/**
 * This class is used to represent game positions. It uses a 2-dimensional char
 * array for the board and a Boolean to keep track of which player has the move.
 *
 * @author Henrik Bj&ouml;rklund
 */
public class OthelloPosition {

    /**
     * For a normal Othello game, BOARD_SIZE is 8.
     */
    protected static final int BOARD_SIZE = 8;

    /**
     * True if the first player (white) has the move.
     */
    protected boolean maxPlayer;

    /**
     * The representation of the board. For convenience, the array actually has
     * two columns and two rows more that the actual game board. The 'middle' is
     * used for the board. The first index is for rows, and the second for
     * columns. This means that for a standard 8x8 game board,
     * <code>board[1][1]</code> represents the upper left corner,
     * <code>board[1][8]</code> the upper right corner, <code>board[8][1]</code>
     * the lower left corner, and <code>board[8][8]</code> the lower left
     * corner. In the array, the charachters 'E', 'W', and 'B' are used to
     * represent empty, white, and black board squares, respectively.
     */
    protected char[][] board;

    private int nrToFlip = 0;
    //private List<String> directions = new ArrayList<String>();

    /**
     * Creates a new position and sets all squares to empty.
     */
    public OthelloPosition() {
        board = new char[BOARD_SIZE + 2][BOARD_SIZE + 2];
        for (int i = 0; i < BOARD_SIZE + 2; i++) {
            for (int j = 0; j < BOARD_SIZE + 2; j++) {
                board[i][j] = 'E';
            }
        }

    }

    public OthelloPosition(String s) {
        if (s.length() != 65) {
            board = new char[BOARD_SIZE + 2][BOARD_SIZE + 2];
            for (int i = 0; i < BOARD_SIZE + 2; i++) {
                for (int j = 0; j < BOARD_SIZE + 2; j++) {
                    board[i][j] = 'E';
                }
            }
        } else {
            board = new char[BOARD_SIZE + 2][BOARD_SIZE + 2];
            if (s.charAt(0) == 'W') {
                maxPlayer = true;
            } else {
                maxPlayer = false;
            }
            for (int i = 1; i <= 64; i++) {
                char c;
                if (s.charAt(i) == 'E') {
                    c = 'E';
                } else if (s.charAt(i) == 'O') {
                    c = 'W';
                } else {
                    c = 'B';
                }
                int column = ((i - 1) % 8) + 1;
                int row = (i - 1) / 8 + 1;
                board[row][column] = c;
                /* board[4][3] = 'W';
                board[3][3] = 'B'; */
                //board[3][5] = 'B';
            }
        }

    }

    /**
     * Initializes the position by placing four markers in the middle of the
     * board.
     */
    public void initialize() {
        board[BOARD_SIZE / 2][BOARD_SIZE / 2] = board[BOARD_SIZE / 2 + 1][BOARD_SIZE / 2 + 1] = 'W';
        board[BOARD_SIZE / 2][BOARD_SIZE / 2 + 1] = board[BOARD_SIZE / 2 + 1][BOARD_SIZE / 2] = 'B';
        maxPlayer = true;
    }

    /* getMoves and helper functions */
    /**
     * Returns a linked list of <code>OthelloAction</code> representing all
     * possible moves in the position. If the list is empty, there are no legal
     * moves for the player who has the move.
     */
    public LinkedList<OthelloAction> getMoves() {
        boolean[][] candidates = new boolean[BOARD_SIZE][BOARD_SIZE];
        LinkedList<OthelloAction> moves = new LinkedList<OthelloAction>();
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                candidates[i][j] = isCandidate(i + 1, j + 1);
            }
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (candidates[i][j]) {
                    if (isMove(i + 1, j + 1)) {
                        moves.add(new OthelloAction(i + 1, j + 1));
                    }
                }
            }
        }
        return moves;
    }

    /**
     * Check if it is possible to do a move from this position (aka able to flip
     * tiles)
     */
    private boolean isMove(int row, int column) {
        if (checkNorth(row, column)) {
            //directions.add("N");
            return true;
        }
        if (checkNorthEast(row, column)) {
            //directions.add("NE");
            return true;
        }
        if (checkEast(row, column)) {
            //directions.add("E");
            return true;
        }
        if (checkSouthEast(row, column)) {
            //directions.add("SE");
            return true;
        }
        if (checkSouth(row, column)) {
            //  directions.add("S");
            return true;
        }
        if (checkSouthWest(row, column)) {
            //directions.add("SW");
            return true;
        }
        if (checkWest(row, column)) {
            //directions.add("W");
            return true;
        }
        if (checkNorthWest(row, column)) {
            //directions.add("NW");
            return true;
        }

        return false;
    }

    /**
     * Check if it is possible to do a move to the north from this position
     */
    private boolean checkNorth(int row, int column) {
        if (!isOpponentSquare(row - 1, column)) {
            return false;
        }
        for (int i = row - 2; i > 0; i--) {
            nrToFlip++;
            if (isFree(i, column)) {
                return false;
            }
            if (isOwnSquare(i, column)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the east from this position
     */
    private boolean checkEast(int row, int column) {
        if (!isOpponentSquare(row, column + 1)) {
            return false;
        }
        for (int i = column + 2; i <= BOARD_SIZE; i++) {
            nrToFlip++;
            if (isFree(row, i)) {
                return false;
            }
            if (isOwnSquare(row, i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the south from this position
     */
    private boolean checkSouth(int row, int column) {
        if (!isOpponentSquare(row + 1, column)) {
            return false;
        }
        for (int i = row + 2; i <= BOARD_SIZE; i++) {
            nrToFlip++;
            if (isFree(i, column)) {
                return false;
            }
            if (isOwnSquare(i, column)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the west from this position
     */
    private boolean checkWest(int row, int column) {
        if (!isOpponentSquare(row, column - 1)) {
            return false;
        }
        for (int i = column - 2; i > 0; i--) {
            nrToFlip++;
            if (isFree(row, i)) {
                return false;
            }
            if (isOwnSquare(row, i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the northest from this position
     */
    private boolean checkNorthEast(int row, int column) {
        if (!isOpponentSquare(row - 1, column + 1)) {
            return false;
        }
        for (int i = 2; row - i > 0 && column + i <= BOARD_SIZE; i++) {
            nrToFlip++;
            if (isFree(row - i, column + i)) {
                return false;
            }
            if (isOwnSquare(row - i, column + i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the southeast from this position
     */
    private boolean checkSouthEast(int row, int column) {
        if (!isOpponentSquare(row + 1, column + 1)) {
            return false;
        }
        for (int i = 2; row + i <= BOARD_SIZE && column + i <= BOARD_SIZE; i++) {
            nrToFlip++;
            if (isFree(row + i, column + i)) {
                return false;
            }
            if (isOwnSquare(row + i, column + i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the soutwest from this position
     */
    private boolean checkSouthWest(int row, int column) {
        if (!isOpponentSquare(row + 1, column - 1)) {
            return false;
        }
        for (int i = 2; row + i <= BOARD_SIZE && column - i > 0; i++) {
            nrToFlip++;
            if (isFree(row + i, column - i)) {
                return false;
            }
            if (isOwnSquare(row + i, column - i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if it is possible to do a move to the northwest from this position
     */
    private boolean checkNorthWest(int row, int column) {
        if (!isOpponentSquare(row - 1, column - 1)) {
            return false;
        }
        for (int i = 2; row - i > 0 && column - i > 0; i++) {
            nrToFlip++;
            if (isFree(row - i, column - i)) {
                return false;
            }
            if (isOwnSquare(row - i, column - i)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if the position is occupied by the opponent
     */
    private boolean isOpponentSquare(int row, int column) {
        if (maxPlayer && (board[row][column] == 'B')) {
            return true;
        }
        if (!maxPlayer && (board[row][column] == 'W')) {
            return true;
        }
        return false;
    }

    /**
     * Check if the position is occupied by the player
     */
    private boolean isOwnSquare(int row, int column) {
        if (!maxPlayer && (board[row][column] == 'B')) {
            return true;
        }
        if (maxPlayer && (board[row][column] == 'W')) {
            return true;
        }
        return false;
    }

    /**
     * Check if the position is a candidate for a move (not empty and has a
     * neighbour)
     *
     * @return true if it is a candidate
     */
    private boolean isCandidate(int row, int column) {
        if (!isFree(row, column)) {
            return false;
        }
        if (hasNeighbor(row, column)) {
            return true;
        }
        return false;
    }

    /**
     * Check if the position has any non-empty squares
     *
     * @return true if is has any neighbours
     */
    private boolean hasNeighbor(int row, int column) {
        if (!isFree(row - 1, column)) {
            return true;
        }
        if (!isFree(row - 1, column + 1)) {
            return true;
        }
        if (!isFree(row, column + 1)) {
            return true;
        }
        if (!isFree(row + 1, column + 1)) {
            return true;
        }
        if (!isFree(row + 1, column)) {
            return true;
        }
        if (!isFree(row + 1, column - 1)) {
            return true;
        }
        if (!isFree(row, column - 1)) {
            return true;
        }
        if (!isFree(row - 1, column - 1)) {
            return true;
        }
        return false;
    }

    /**
     * Check if the position is free/empty
     */
    private boolean isFree(int row, int column) {
        if (board[row][column] == 'E') {
            return true;
        }
        return false;
    }

    /* toMove */
    /**
     * Returns true if the first player (white) has the move, otherwise false.
     */
    public boolean toMove() {
        return maxPlayer;
    }

    /* makeMove and helper functions */
    /**
     * Returns the position resulting from making the move <code>action</code>
     * in the current position. Observe that this also changes the player to
     * move next.
     */
    public OthelloPosition makeMove(OthelloAction action) throws IllegalMoveException {
        /*
         * TODO: write the code for this method and whatever helper functions it needs.
         */

        //Testing new branch
        OthelloPosition clonedPosition = this.clone();

        // Get all possible moves for the player and print them
        LinkedList<OthelloAction> list = clonedPosition.getMoves();
        System.out.println("Possible moves were:");
        for (OthelloAction othelloAction : list) {
            System.out.println("Possible move: " + othelloAction.row + ", " + othelloAction.column);
        }

        // Passing move
        if (action.pass || getMoves().isEmpty()) {
            clonedPosition.maxPlayer = !clonedPosition.maxPlayer;
            System.out.println("Passing move");
            return clonedPosition;
        }

        int row = action.row;
        int column = action.column;

        char player;
        if (clonedPosition.maxPlayer) {
            player = 'W';
        } else {
            player = 'B';
        }

        if (maxPlayer) {
            System.out.println("White's move");
        } else {
            System.out.println("Black's move");
        }

        nrToFlip = 0;
        //directions.clear();

        // Putting the move on the board
        if (isCandidate(row, column) && isMove(row, column)) {
            // If isMove is true here we have to flip the tiles
            System.out.println("Making a move...");
            clonedPosition.board[row][column] = player;
            System.out.println("will flip " + nrToFlip + " tiles. Might not work");
            List<String> directions = computeDirections(row, column);
            System.out.println("Directions to flip should be: " + directions);
            clonedPosition.checkDirectionsToFlip(row, column, directions);
        } else {
            throw new IllegalMoveException(action);
            //System.out.println("No move");
        }

        // Change what player has the move
        clonedPosition.maxPlayer = !clonedPosition.maxPlayer;

        return clonedPosition;
    }

    /**
     * Computes the directions in which the tiles are to be flipped and saves them in a list
     * @param row
     * @param col
     * @return list of directions (N, NE, E, SE, S, SW, W, NW)
     */
    private List<String> computeDirections(int row, int col) {
        List<String> directions = new ArrayList<>();
        if (checkNorth(row, col)) {
            directions.add("N");
        }
        if (checkNorthEast(row, col)) {
            directions.add("NE");
        }
        if (checkEast(row, col)) {
            directions.add("E");
        }
        if (checkSouthEast(row, col)) {
            directions.add("SE");
        }
        if (checkSouth(row, col)) {
            directions.add("S");
        }
        if (checkSouthWest(row, col)) {
            directions.add("SW");
        }
        if (checkWest(row, col)) {
            directions.add("W");
        }
        if (checkNorthWest(row, col)) {
            directions.add("NW");
        }
        return directions;
    }

    /**
     * Checks in what direction the tiles are to be flipped and calls the flipmethod. Uses -1 for left and up, 0 for no change, and 1 for right and down.
     * @param row
     * @param col
     * @param directions
     */
    private void checkDirectionsToFlip(int row, int col, List<String> directions) {
        for (String dir : directions) {
            System.out.println("Direction to flip: " + dir);
            switch (dir) {
                case "N":
                    flipDirection(row, col, -1, 0);
                    System.out.println("Flipping north");
                    break;
                case "NE":
                    flipDirection(row, col, -1, 1);
                    System.out.println("Flipping northeast");
                    break;
                case "E":
                    flipDirection(row, col, 0, 1);
                    System.out.println("Flipping east");
                    break;
                case "SE":
                    flipDirection(row, col, 1, 1);
                    System.out.println("Flipping southeast");
                    break;
                case "S":
                    flipDirection(row, col, 1, 0);
                    System.out.println("Flipping south");
                    break;
                case "SW":
                    flipDirection(row, col, 1, -1);
                    System.out.println("Flipping southwest");
                    break;
                case "W":
                    flipDirection(row, col, 0, -1);
                    System.out.println("Flipping west");
                    break;
                case "NW":
                    flipDirection(row, col, -1, -1);
                    System.out.println("Flipping northwest");
                    break;
            }
        }
    }

    /**
     * Flips the opponent tiles until reaching the player's own tile
     *
     * @param row
     * @param col
     * @param dRow
     * @param dCol
     */
    private void flipDirection(int row, int col, int dRow, int dCol) {
        char player;
        char opponent;

        if (maxPlayer) {
            player = 'W';
            opponent = 'B';
        } else {
            player = 'B';
            opponent = 'W';
        }

        int r = row + dRow;
        int c = col + dCol;

        while (board[r][c] == opponent) {
            board[r][c] = player;  // Flip the tiles to current player
            r = r + dRow;          // Move in the specified direction until we reach our own tile
            c = c + dCol;
        }
    }

    /**
     * Returns a new <code>OthelloPosition</code>, identical to the current one.
     */
    protected OthelloPosition clone() {
        OthelloPosition newPosition = new OthelloPosition();
        newPosition.maxPlayer = maxPlayer;
        for (int i = 0; i < BOARD_SIZE + 2; i++) {
            for (int j = 0; j < BOARD_SIZE + 2; j++) {
                newPosition.board[i][j] = board[i][j];
            }
        }
        return newPosition;
    }

    /* illustrate and other output functions */
    /**
     * Draws an ASCII representation of the position. White squares are marked
     * by '0' while black squares are marked by 'X'.
     */
    public void illustrate() {
        System.out.print("   ");
        for (int i = 1; i <= BOARD_SIZE; i++) {
            System.out.print("| " + i + " ");
        }
        System.out.println("|");
        printHorizontalBorder();
        for (int i = 1; i <= BOARD_SIZE; i++) {
            System.out.print(" " + i + " ");
            for (int j = 1; j <= BOARD_SIZE; j++) {
                if (board[i][j] == 'W') {
                    System.out.print("| 0 ");
                } else if (board[i][j] == 'B') {
                    System.out.print("| X ");
                } else {
                    System.out.print("|   ");
                }
            }
            System.out.println("| " + i + " ");
            printHorizontalBorder();
        }
        System.out.print("   ");
        for (int i = 1; i <= BOARD_SIZE; i++) {
            System.out.print("| " + i + " ");
        }
        System.out.println("|\n");
    }

    private void printHorizontalBorder() {
        System.out.print("---");
        for (int i = 1; i <= BOARD_SIZE; i++) {
            System.out.print("|---");
        }
        System.out.println("|---");
    }

    public String toString() {
        String s = "";
        char c, d;
        if (maxPlayer) {
            s += "W";
        } else {
            s += "B";
        }
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                d = board[i][j];
                if (d == 'W') {
                    c = 'O';
                } else if (d == 'B') {
                    c = 'X';
                } else {
                    c = 'E';
                }
                s += c;
            }
        }
        return s;
    }

}
