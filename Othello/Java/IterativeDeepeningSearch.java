/**
 * Implements Iterative Deepening Search to find the best possible move.
 *
 * @author dv23lgn
 *
 */
public class IterativeDeepeningSearch {
    private final long maxTimeNano;
    private final OthelloAlgorithm algorithm;

    /**
     * Creates a new IDS object with a specified algorithm and time limit.
     */
    public IterativeDeepeningSearch(OthelloAlgorithm algorithm, long maxTimeNano) {
        this.algorithm = algorithm;
        this.maxTimeNano = maxTimeNano;
    }

    /**
     * Finds and returns the best move by executing the algorithm with increasing
     * depth. Saves the best move from the last finished search.
     * Returns null if the game is over.
     */
    public OthelloAction findBestMove(OthelloPosition pos) {
        long startTime = System.nanoTime();
        int depth = 1;
        OthelloAction move = null;

        while (System.nanoTime() - startTime <= maxTimeNano && depth < pos.spacesLeft() * 2) {
            algorithm.setSearchDepth(depth);
            algorithm.setTimeLimit(maxTimeNano, startTime);

            OthelloAction bestMove = algorithm.evaluate(pos);
            if (bestMove != null) {
                move = bestMove;
            }
            depth++;
        }
        return move;
    }
}
