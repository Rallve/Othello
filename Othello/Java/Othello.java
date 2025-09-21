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
     */
    public static void main(String[] args) {
		String posString;
		long maxTimeNano;
		OthelloAlgorithm algorithm;
		OthelloPosition pos;

        maxTimeNano = switch (args.length) {
            case 1 -> {
                posString = args[0];
                yield 5_000_000_000L;
            }
            case 2 -> {
                posString = args[0];
                yield Long.parseLong(args[1]) * 1_000_000_000L;
            }
            default -> {
                posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
                yield 2_000_000_000L;
            }
        };

		pos = new OthelloPosition(posString);

        if (posString.startsWith("W")) {
            algorithm = new AlphaBeta(new CustomEvaluatorWhite());
        } else {
            algorithm = new AlphaBeta(new CustomEvaluatorBlack());
        }

		IterativeDeepeningSearch ids = new IterativeDeepeningSearch(algorithm, maxTimeNano);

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
}
