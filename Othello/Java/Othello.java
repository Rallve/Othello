
import java.util.Scanner;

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
        OthelloPosition pos;
        OthelloAlgorithm algorithm;
        OthelloAction move = new OthelloAction(-1, -1, true);

        if (args.length > 0) {
            posString = args[0];
        } else {
            posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
        }
        //System.out.println(posString);
        pos = new OthelloPosition(posString);
        pos.illustrate(); //Only for debugging. The test script has its own print method

        // Which evaluator (heuristics) should be used
        algorithm = new AlphaBeta(new CountingEvaluator());

        Scanner scanner = new Scanner(System.in);
        long maxTimeNano = 10_000_000_000L;

        OthelloPosition newpos;
        newpos = pos;
        int i = 0;
        while (i < 60) {
            move = algorithm.evaluate(newpos);
            i++;
            try {
				System.out.println((newpos.toMove() ? "Black" : "White") + " move:");
                newpos = newpos.makeMove(move);
                move.print();
                
                newpos.illustrate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* while (true) {
			System.out.println((pos.toMove() ? "White" : "Black") + " move:");
			if (pos.toMove()) {
				long startTime = System.nanoTime();
				int depth = 1;

				// Also, change it to cancel mid-search if the time limit is reached.
				// Save the best move from previous searches.
				while (System.nanoTime() - startTime <= maxTimeNano) {
					algorithm.setSearchDepth(depth);
					algorithm.setTimeLimit(maxTimeNano, startTime); // Is it okay to change the interface?

					OthelloAction bestMove = algorithm.evaluate(pos);
					if (bestMove != null) {
						move = bestMove;
					}
					depth++;
				}
				System.out.println("IDS finished in " + ((System.nanoTime() - startTime) / 1000000) + " ms at depth " + (depth - 1) + ". (Max: " + (maxTimeNano / 1000000) + " ms.)");
			} else {
				System.out.println("Enter your move: ");
				String userInput = scanner.nextLine();
				move = new OthelloAction(userInput);
			}

			try {
				move.print();
				pos = pos.makeMove(move);
				pos.illustrate();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} */
    }
}
