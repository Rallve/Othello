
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
        OthelloAction move;

        if (args.length > 0) {
            posString = args[0];
        } else {
            posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
        }
        //System.out.println(posString);
        pos = new OthelloPosition(posString);
        pos.illustrate(); //Only for debugging. The test script has its own print method

        // Which evaluator (heuristics) should be used
        //algorithm = new AlphaBeta(new CountingEvaluator());
		algorithm = new AlphaBeta(new CustomEvaluator());
        // ---------------------------------------------------------------------
        // TODO: replace the fixed-depth implementation with Iterative Deepening Search
        // ---------------------------------------------------------------------
        // Set the depth that AlbphaBeta will search to.
        algorithm.setSearchDepth(1);
        // Evaluate the position
        //move = algorithm.evaluate(pos);
        // Send the chosen move to stdout (print it)
        //move.print();
		OthelloPosition newpos;
		newpos = pos;
		int i = 0;
        while (i < 60) {
            move = algorithm.evaluate(newpos);
			i++;
            try {
                newpos = newpos.makeMove(move);
                move.print();
				System.out.println((newpos.toMove() ? "Black" : "White") + " move:");
                newpos.illustrate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println((pos.toMove() ? "White" : "Black") + " move:");
			if (pos.toMove()) {
				move = algorithm.evaluate(pos);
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
		}*/
    }
}
