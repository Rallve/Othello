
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

        if (args.length == 3) {
            System.out.println("3 arguments given");
        }

        if (args.length == 2) {
            System.out.println("2 arguments given");
        }

        if (args.length == 4) {
            System.out.println("4 arguments given");
        }

        System.out.println("Number of arguments: " + args.length);
        //System.out.println("Argument 0: " + args[0]);
        System.out.println("test");

        if (args.length > 0) {
            posString = args[0];
        } else {
            posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
        }
        System.out.println(posString);
        pos = new OthelloPosition(posString);
        System.out.println("position " + pos);
        pos.illustrate(); //Only for debugging. The test script has it's own print method

        // Which evaluator (heuristics) should be used
        algorithm = new AlphaBeta(new CountingEvaluator());
        // ---------------------------------------------------------------------
        // TODO: replace the fixed-depth implementation with Iterative Deepening Search
        // ---------------------------------------------------------------------
        // Set the depth that AlbphaBeta will search to.
        algorithm.setSearchDepth(7);
        // Evaluate the position
        move = algorithm.evaluate(pos);

        OthelloAction testMove = new OthelloAction("(3,5)");
        OthelloAction testMove1 = new OthelloAction(3, 4);
        OthelloAction testMove2 = new OthelloAction(2, 5);

        try {
            pos = pos.makeMove(move);
            move.print();
            pos.illustrate();

            pos = pos.makeMove(testMove);
            testMove.print();
            pos.illustrate();

            pos = pos.makeMove(testMove1);
            testMove1.print();
            pos.illustrate();

            pos = pos.makeMove(testMove2);
            testMove2.print();
            pos.illustrate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send the chosen move to stdout (print it)
    }
}
