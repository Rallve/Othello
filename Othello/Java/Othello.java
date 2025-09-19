
import java.util.Scanner;

public class Othello {

    private static long maxTimeNano;
    private static OthelloAlgorithm oldHeuristic;
    private static OthelloAlgorithm newHeuristic;
    private static OthelloPosition pos;
    private static OthelloAction move = new OthelloAction(-1, -1, true);
    private static int i = 0;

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
        // OthelloPosition pos;
        // OthelloAlgorithm oldHeuristics;
        // OthelloAlgorithm newHeuristic;
        // OthelloAction move = new OthelloAction(-1, -1, true);

        if (args.length > 0) {
            posString = args[0];
        } else {
            posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";

        }
        pos = new OthelloPosition(posString);
        // pos.illustrate(); //Only for debugging. The test script has its own print method

        Scanner scanner = new Scanner(System.in);
        //long maxTimeNano = 5_000_000_000L;

        maxTimeNano = 1_000_000L;
        // maxTimeNano = Long.parseLong(args[1]);

        // algorithm = new AlphaBeta(new CustomEvaluator());
        oldHeuristic = new AlphaBeta(new CountingEvaluator());
        newHeuristic = new AlphaBeta(new CustomEvaluator());
        // System.out.println("time: " + maxTimeNano);

        // newHeuristic.setSearchDepth(1);
        // newHeuristic.setTimeLimit(maxTimeNano, System.nanoTime());

        /*  oldHeuristics.setSearchDepth(1);
        oldHeuristics.setTimeLimit(maxTimeNano, System.nanoTime());
        OthelloAction bestMove = oldHeuristics.evaluate(pos);
        
        if (bestMove != null) {
            move = bestMove;
        } */
        while (i < 62) {
            i++;
            findBestMove();
            try {
                move.print();
                pos = pos.makeMove(move);
                pos.illustrate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* OthelloPosition newpos;
        newpos = pos;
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
        } */
 /* 
        while (i < 62) {
            i++;
            System.out.println((pos.toMove() ? "White" : "Black") + " move:");
            if (pos.toMove()) {
                long startTime = System.nanoTime();
                int depth = 1;

                // Also, change it to cancel mid-search if the time limit is reached.
                // Save the best move from previous searches.

                //white
                while (System.nanoTime() - startTime <= maxTimeNano) {
                    newHeuristic.setSearchDepth(depth);
                    newHeuristic.setTimeLimit(maxTimeNano, startTime); 
                    OthelloAction bestMove = newHeuristic.evaluate(pos);

                    //oldHeuristics.setSearchDepth(depth);
                    //oldHeuristics.setTimeLimit(maxTimeNano, startTime);
                    //OthelloAction bestMove = oldHeuristics.evaluate(pos);
                    if (bestMove != null) {
                        move = bestMove;
                    }
                    depth++;
                }
                System.out.println("IDS finished in " + ((System.nanoTime() - startTime) / 1000000) + " ms at depth " + (depth - 1) + ". (Max: " + (maxTimeNano / 1000000) + " ms.)");
            } else {
                // System.out.println("Enter your move: ");
				// String userInput = scanner.nextLine();
				// move = new OthelloAction(userInput);


                //black
                long startTime = System.nanoTime();
                int depth = 1;
                while (System.nanoTime() - startTime <= maxTimeNano) {

                    oldHeuristics.setSearchDepth(depth);
                    oldHeuristics.setTimeLimit(maxTimeNano, startTime); 
                    OthelloAction bestMove = oldHeuristics.evaluate(pos);

                    // newHeuristic.setSearchDepth(depth);
                    // newHeuristic.setTimeLimit(maxTimeNano, startTime); 
                    // OthelloAction bestMove = newHeuristic.evaluate(pos);
                    if (bestMove != null) {
                        move = bestMove;
                    }
                    depth++;
                }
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

    private static void findBestMove() {

        /*  System.out.println((pos.toMove() ? "White" : "Black") + " move:");
        if (pos.toMove()) {
            long startTime = System.nanoTime();
            int depth = 1;

            //white
            while (System.nanoTime() - startTime <= maxTimeNano) {
                oldHeuristic.setSearchDepth(depth);
                oldHeuristic.setTimeLimit(maxTimeNano, startTime);
                OthelloAction bestMove = oldHeuristic.evaluate(pos);
                if (bestMove != null) {
                    move = bestMove;
                }
                depth++;
            }
        } else {
            //black
            long startTime = System.nanoTime();
            int depth = 1;
            while (System.nanoTime() - startTime <= maxTimeNano) {

                newHeuristic.setSearchDepth(depth);
                newHeuristic.setTimeLimit(maxTimeNano, startTime);
                OthelloAction bestMove = newHeuristic.evaluate(pos);

                if (bestMove != null) {
                    move = bestMove;
                }
                depth++;
            }
        } */
        long startTime = System.nanoTime();
        int depth = 1;
        
        while (System.nanoTime() - startTime <= maxTimeNano) {
            newHeuristic.setSearchDepth(depth);
            newHeuristic.setTimeLimit(maxTimeNano, startTime);

            OthelloAction bestMove = newHeuristic.evaluate(pos);
            if (bestMove != null) {
                move = bestMove;
            }
            depth++;
        }
    }
}
