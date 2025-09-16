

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
        move.print();
        pos.illustrate();

        /* 
        while (true) {
            System.out.println((pos.maxPlayer ? "White" : "Black") + " move:");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter your move: ");
            String userInput = scanner.nextLine();
            move = new OthelloAction(userInput);

            try {
                move.print();
                pos = pos.makeMove(move);
                pos.illustrate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
 */
        /*  OthelloAction testMove = new OthelloAction("(2,5)");
        OthelloAction testMove1 = new OthelloAction(3, 6);
        OthelloAction testMove2 = new OthelloAction(4, 6);
        OthelloAction testMove3 = new OthelloAction(3, 4);
        OthelloAction testMove4 = new OthelloAction(7, 6);
        OthelloAction testMove5 = new OthelloAction(6, 6); */

 /* try {            
            

            testMove.print();
            pos = pos.makeMove(testMove);
            pos.illustrate();

            testMove1.print();
            pos = pos.makeMove(testMove1);
            pos.illustrate();
            
            testMove2.print();
            pos = pos.makeMove(testMove2);
            pos.illustrate();

            
            testMove3.print();
            pos = pos.makeMove(testMove3);
            pos.illustrate();

            
            testMove4.print();
            pos = pos.makeMove(testMove4);
            pos.illustrate();

            testMove5.print();
            pos = pos.makeMove(testMove5);  
            pos.illustrate(); 
        } catch (Exception e) {
            e.printStackTrace();
        } 
         */
        // Send the chosen move to stdout (print it)
    }
}
