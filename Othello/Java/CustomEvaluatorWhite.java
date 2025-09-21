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

    @Override
    public int evaluate(OthelloPosition position) {
        int mobilityScore = 0;
        //int cornerScore = 0;
        int stabilityScore = 0;
        int tileDifference = 0;
        int positionalScore = 0;

        positionalScore = calcPositionscore(position);
        mobilityScore = calcMobility(position);
        tileDifference = calcTileDifference(position);
        stabilityScore = calcStability(position);

        return mobilityScore + stabilityScore + tileDifference + positionalScore;
    }

    // Calculates scores for black and white based on fixed positional values
    public int calcPositionscore(OthelloPosition pos) {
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
        return score; // Positive score is good for white, negative for black
    }

    // Calculates the nr of moves each player has and returns the difference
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

        return 100 * (whiteMoves - blackMoves) / total; // Positive score is good for white, negative for black
        //return 100 * (blackMoves - whiteMoves) / total; // Positive score is good for white, negative for black
    }

    // Calculates the difference in number of tiles on the board as a % of total tiles placed
    public int calcTileDifference(OthelloPosition pos) {
        OthelloPosition position = (OthelloPosition) pos;
        int blackSquares = 0;
        int whiteSquares = 0;
        for (int i = 1; i <= OthelloPosition.BOARD_SIZE; i++) {
            for (int j = 1; j <= OthelloPosition.BOARD_SIZE; j++) {
                if (position.board[i][j] == 'W') {
                    whiteSquares++;
                }
                if (position.board[i][j] == 'B') {
                    blackSquares++;
                }
            }
        }

        int total = whiteSquares + blackSquares;
        if (total == 0) {
            return 0;
        }

        return 100 * (whiteSquares - blackSquares)/ total; // Positive score is good for white, negative for black
        //return 100 * (blackSquares - whiteSquares) / total; // Positive score is good for white, negative for black
    }

    public int calcStability(OthelloPosition pos) {
        int score = 0;
        score += checkCorner(1, 1, "top-left", pos);
        score += checkCorner(1, 8, "top-right", pos);
        score += checkCorner(8, 8, "bottom-right", pos);
        score += checkCorner(8, 1, "bottom-left", pos);

        return score;
    }

    //Helper function to stability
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
                } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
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
                } else if (cornerOwner == 'B') {
                    blackStable++;
                }
            }

            // Remove corner tile that we counted twice
            if (cornerOwner == 'W') {
                whiteStable--;
            } else if (cornerOwner == 'B') {
                blackStable--;
            }
        }

        return whiteStable - blackStable;
        //return blackStable - whiteStable;
    }
}