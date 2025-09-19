public class IterativeDeepeningSearch {
    private final long maxTimeNano;
    private final OthelloAlgorithm algorithm;

    public IterativeDeepeningSearch(OthelloAlgorithm algorithm, long maxTimeNano) {
        this.algorithm = algorithm;
        this.maxTimeNano = maxTimeNano;
    }

    public OthelloAction findBestMove(OthelloPosition pos) {
        long startTime = System.nanoTime();
        int depth = 1;
        OthelloAction move = null;

        // Reminder: Test whether the depth condition actually works
        while (System.nanoTime() - startTime <= maxTimeNano || depth * 2 > pos.spacesLeft()) {
            algorithm.setSearchDepth(depth);
            algorithm.setTimeLimit(maxTimeNano, startTime);

            OthelloAction bestMove = algorithm.evaluate(pos);
            if (bestMove != null) {
                move = bestMove;
            }
            depth++;
        }

        if (move == null) {
            System.err.println("No best move was found!");
        }

        return move;
    }
}
