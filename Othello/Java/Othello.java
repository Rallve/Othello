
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
        OthelloAlgorithm custom;

        /* maxTimeNano = switch (args.length) {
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
        yield 1000_000_000L;
        }
        }; */
        posString = "WEEEEEEEEEEEEEEEEEEEEEEEEEEEOXEEEEEEXOEEEEEEEEEEEEEEEEEEEEEEEEEEE";
        maxTimeNano = 1_000_000_000L;
        switch (args.length) {
            case 0:
                System.err.println("0 args given");
                System.err.println("Usage: java Othello position_string time_limit_seconds");
                System.exit(1);
            case 1:
                System.err.println("Only one argument given.");
                System.err.println("Usage: java Othello position_string time_limit_seconds");
                System.exit(1);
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
        // pos.illustrate(); //Only for debugging. The test script has its own print method

        if (posString.charAt(0) == 'W') {
            custom = new AlphaBeta(new CustomEvaluatorWhite());
        } else {
            custom = new AlphaBeta(new CustomEvaluatorBlack());
        }

        /* for (String arg : args) {
            System.out.println("arg: " + arg);
        } */
        // System.out.println("Pos string: " + posString);
        // System.out.println("To start: " + posString.charAt(0));
        algorithm = new AlphaBeta(new CountingEvaluator());
        IterativeDeepeningSearch ids = new IterativeDeepeningSearch(algorithm, maxTimeNano);
        IterativeDeepeningSearch customIds = new IterativeDeepeningSearch(custom, maxTimeNano);

        // Scanner scanner = new Scanner(System.in);
        // testProgram(pos, ids, customIds);
        runRealProgram(pos, customIds);

    }

    private static void runRealProgram(OthelloPosition pos, IterativeDeepeningSearch ids) {
        OthelloAction move;
        move = ids.findBestMove(pos);
        try {
            move.print();
            pos = pos.makeMove(move);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void testProgram(OthelloPosition pos, IterativeDeepeningSearch ids) {
        int i = 0;
        while (i < 62) {
            i++;
            OthelloAction move;
            System.out.println((pos.toMove() ? "White" : "Black") + " move:");
            // white
            if (pos.toMove()) {
                move = ids.findBestMove(pos);

                //System.out.println("IDS finished in " + ((System.nanoTime() - startTime) / 1000000) + " ms at depth " + (depth - 1) + ". (Max: " + (maxTimeNano / 1000000) + " ms.)");
                //lack
            } else {
                /* System.out.println("Enter your move: ");
				String userInput = scanner.nextLine();
				move = new OthelloAction(userInput); */
                move = ids.findBestMove(pos);
            }

            try {
                move.print();
                pos = pos.makeMove(move);
                pos.illustrate();

                if (pos.isGameOver()) {
                    break;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
