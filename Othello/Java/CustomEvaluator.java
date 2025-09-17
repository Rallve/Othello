
public class CustomEvaluator implements OthelloEvaluator {

    final int[][] scoreBoard = {
        {120, -20, 20, 5, 5, 20, -20, 120},
        {-20, -40, -5, -5, -5, -5, -40, -20},
        {20, -5, 15, 3, 3, 15, -5, 20},
        {5, -5, 3, 3, 3, 3, -5, 5},
        {5, -5, 3, 3, 3, 3, -5, 5},
        {20, -5, 15, 3, 3, 15, -5, 20},
        {-20, -40, -5, -5, -5, -5, -40, -20},
        {120, -20, 20, 5, 5, 20, -20, 120}
    };

    @Override
    public int evaluate(OthelloPosition position) {
        int mobilityScore = 0;
        int cornerScore = 0;
        int stabilityScore = 0;
        int parityScore = 0;
        int positionalScore = 0;

        int whitePlayer = 0;
        int blackPlayer = 0;

        positionalScore = calcPositionscore(position);
        mobilityScore = calcMobility(position);

        return mobilityScore + cornerScore
                + stabilityScore + parityScore + positionalScore;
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
        
        return whiteMoves - blackMoves; // Positive score is good for white, negative for black
    }

}
