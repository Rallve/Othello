
public class Othello {

    /**
     * Main entry point for the Othello game search.
     *
     * Current behavior: - Uses Alpha-Beta pruning with a fixed search depth. -
     * Prints the best move found at that depth.
     *
     * Assignment requirement: - Replace fixed-depth search with Iterative
     * Deepening Search (IDS) that respects a time limit (provided as an
     * argument).
     *
     * Usage: java Othello <position_string> <time_limit_seconds>
     *
     * Args: arg0: Position string (length 65, board representation). arg1: Time
     * limit in seconds for IDS (float or int).
     *
     *
     * Author: Henrik Björklund
     * Edited by c17sal/dv23lgn
     */
    public static void main(String[] args) {
        String posString;
        long maxTimeNano;
        OthelloAlgorithm countingAlgorithm;
        OthelloPosition pos;
        OthelloAlgorithm customAlgorithm;

        posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
        maxTimeNano = 1_000_000_000L;
        switch (args.length) {
            case 0:
                System.err.println("0 args given");
                System.err.println("Usage: java Othello position_string time_limit_seconds");
                //System.exit(1);
                break;
            case 1:
                System.err.println("Only one argument given.");
                System.err.println("Usage: java Othello position_string time_limit_seconds");
                //System.exit(1);
                break;
            case 2:
                posString = args[0];
                maxTimeNano = Long.parseLong(args[1]) * 1_000_000_000L;
                if (posString.length() > 65) {
                    System.err.println("Error: position string too long, got " + posString.length());
                    System.exit(1);
                }
                if (posString.length() < 65) {
                    System.err.println("Error: position string too short, got " + posString.length());
                    System.exit(1);
                }
                break;
        }

        pos = new OthelloPosition(posString);

        if (posString.charAt(0) == 'W') {
            customAlgorithm = new AlphaBeta(new CustomEvaluatorWhite());
        } else {
            customAlgorithm = new AlphaBeta(new CustomEvaluatorBlack());
        }

        countingAlgorithm = new AlphaBeta(new CountingEvaluator());
        //IterativeDeepeningSearch ids = new IterativeDeepeningSearch(countingAlgorithm, maxTimeNano);
        IterativeDeepeningSearch ids = new IterativeDeepeningSearch(customAlgorithm, maxTimeNano);

        //testProgram(pos, ids);
        runRealProgram(pos, ids);

    }

    /**
     * Makes a the best move found and prints it. For use with the othello script. 
     * @param pos
     * @param ids
     */
    private static void runRealProgram(OthelloPosition pos, IterativeDeepeningSearch ids) {
        OthelloAction move = ids.findBestMove(pos);

        if (move == null) {
            move = new OthelloAction(-1, -1, true);
        }

        try {
            move.print();
            pos.makeMove(move);
        } catch (IllegalMoveException e) {
            System.err.println("Illegal move!");
        }
    }

    /**
     * Only for internal testing when running 2 algorithms against each other.
     * @param pos
     * @param ids
     */
    private static void testProgram(OthelloPosition pos, IterativeDeepeningSearch ids) {
        int i = 0;
        while (i < 62) {
            i++;
            OthelloAction move;
            System.out.println((pos.toMove() ? "White" : "Black") + " move:");
            // white
            if (pos.toMove()) {
                move = ids.findBestMove(pos);
                //black
            } else {
                move = ids.findBestMove(pos);
            }

            if (move == null) {
                move = new OthelloAction(-1, -1, true);
            }
            
            try {
                move.print();
                pos = pos.makeMove(move);
                pos.illustrate();
            } catch (IllegalMoveException e) {
                System.err.println("Illegal move!");
            }
        }
    }
}
