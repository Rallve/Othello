
/**
 * Custom evaluator (heuristic) for othello based on 4 properties: mobility, stability, tile difference and positional score.
 * This evaluator is used when the player plays as white.
 */
public class CustomEvaluatorWhite implements OthelloEvaluator {

    final int[][] scoreBoard = {
        {20, -3, 11, 8, 8, 11, -3, 20},
        {-3, -7, -4, 1, 1, -4, -7, -3},
        {11, -4, 2, 2, 2, 2, -4, 11},
        {8, 1, 2, -3, -3, 2, 1, 8},
        {8, 1, 2, -3, -3, 2, 1, 8},
        {11, -4, 2, 2, 2, 2, -4, 11},
        {-3, -7, -4, 1, 1, -4, -7, -3},
        {20, -3, 11, 8, 8, 11, -3, 20}
    };

    /**
     * Evaluates the position based on 4 properties: mobility, stability, tile
     * difference and positional score.
     *
     * @param position
     */
    @Override
    public int evaluate(OthelloPosition position) {
        int mobilityScore;
        int stabilityScore;
        int tileDifference;
        int positionalScore;

        positionalScore = calcPositionScore(position);
        mobilityScore = calcMobility(position);
        tileDifference = calcTileDifference(position);
        stabilityScore = calcStability(position);

        return mobilityScore + stabilityScore + tileDifference + positionalScore;
    }

    /**
     * Scans the board and calculates a score based on fixed positional values
     * for each tile.
     *
     * @param pos
     * @return
     */
    public int calcPositionScore(OthelloPosition pos) {
        int score = 0;
        for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
            for (int j = 1; j <= OthelloPosition.BOARD_SIZE; j++) {
                if (pos.board[i][j] == 'W') {
                    score += scoreBoard[i - 1][j - 1];
                } else if (pos.board[i][j] == 'B') {
                    score -= scoreBoard[i - 1][j - 1];
                }
            }
        }
        return score;
    }

    /**
     * Calculates the nr of moves each player has and returns the difference.
     * *100 and /total is used to normalize the value and get a %
     *
     * @param pos
     * @return
     */
    public int calcMobility(OthelloPosition pos) {

        String s = pos.toString();

        OthelloPosition asWhite = new OthelloPosition("W" + s.substring(1));
        OthelloPosition asBlack = new OthelloPosition("B" + s.substring(1));

        int whiteMoves = asWhite.getMoves().size();
        int blackMoves = asBlack.getMoves().size();

        int total = whiteMoves + blackMoves;

        if (total == 0) {
            return 0;
        }

        return 100 * (whiteMoves - blackMoves) / total;
    }

    /**
     * Calculates the tile difference between white and black. *100 and /total
     * is used to normalize the value and get a %
     *
     * @param pos
     * @return
     */
    public int calcTileDifference(OthelloPosition pos) {
        int blackSquares = 0;
        int whiteSquares = 0;
        for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
            for (int j = 1; j <= OthelloPosition.BOARD_SIZE; j++) {
                if (pos.board[i][j] == 'W') {
                    whiteSquares++;
                }
                if (pos.board[i][j] == 'B') {
                    blackSquares++;
                }
            }
        }

        int total = whiteSquares + blackSquares;
        if (total == 0) {
            return 0;
        }

        return 100 * (whiteSquares - blackSquares) / total;
    }

    /**
     * Calculates the stability of the player by checking how many tiles
     * adjacent to the corners the player has.
     *
     * @param pos
     * @return
     */
    public int calcStability(OthelloPosition pos) {
        int score = 0;
        score += checkCorner(1, 1, "top-left", pos);
        score += checkCorner(1, 8, "top-right", pos);
        score += checkCorner(8, 8, "bottom-right", pos);
        score += checkCorner(8, 1, "bottom-left", pos);

        return score;
    }

    /**
     * Helper function to stability. Counts number of tiles adjacent to a
     * corner.
     *
     * @param row
     * @param column
     * @param corner
     * @param pos
     * @return
     */
    public int checkCorner(int row, int column, String corner, OthelloPosition pos) {
        if (pos.board[row][column] == 'E') {
            return 0;
        }
        int whiteStable = 0;
        int blackStable = 0;
        char cornerOwner;

        if ("top-left".equals(corner)) {
            if (pos.board[row][column] == 'W') {
                cornerOwner = 'W';
            } else {
                cornerOwner = 'B';
            }

            //Move right
            for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
                if (pos.board[row][i] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            //Move down
            for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
                if (pos.board[i][column] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else {
                blackStable--;
            }
        }

        if ("top-right".equals(corner)) {
            if (pos.board[row][column] == 'W') {
                cornerOwner = 'W';
            } else {
                cornerOwner = 'B';
            }

            //Move left
            for (int i = OthelloPosition.BOARD_SIZE; i > 0; i--) {
                if (pos.board[row][i] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            //Move down
            for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
                if (pos.board[i][column] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else {
                blackStable--;
            }
        }

        if ("bottom-right".equals(corner)) {
            if (pos.board[row][column] == 'W') {
                cornerOwner = 'W';
            } else {
                cornerOwner = 'B';
            }

            //Move left
            for (int i = OthelloPosition.BOARD_SIZE; i > 0; i--) {
                if (pos.board[row][i] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            //Move up
            for (int i = OthelloPosition.BOARD_SIZE; i > 0; i--) {
                if (pos.board[i][column] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else {
                blackStable--;
            }
        }

        if ("bottom-left".equals(corner)) {
            if (pos.board[row][column] == 'W') {
                cornerOwner = 'W';
            } else {
                cornerOwner = 'B';
            }

            //Move up
            for (int i = OthelloPosition.BOARD_SIZE; i > 0; i--) {
                if (pos.board[i][column] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            //Move right
            for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
                if (pos.board[row][i] != cornerOwner) {
                    break;
                }
                if (cornerOwner == 'W') {
                    whiteStable++;
                } else {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else {
                blackStable--;
            }
        }

        return whiteStable - blackStable;
    }
}
