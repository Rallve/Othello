
import static java.lang.Math.max;
import static java.lang.Math.min;
import java.util.LinkedList;

/**
 * This is where you implement the alpha-beta algorithm. See
 * <code>OthelloAlgorithm</code> for details
 *
 * @author Henrik Bj&ouml;rklund
 *
 */
public class AlphaBeta implements OthelloAlgorithm {
	protected int searchDepth;
	protected static final int DefaultDepth = 7;
	protected OthelloEvaluator evaluator;
	private OthelloAction bestMove;
	private final int NODE_INTERVAL = 1024;
	private long timeLimit;
	private long startTime;
	private int nodes = 0;
	private boolean abort = false;
	private static final int INF = 999999;
	private static final int NEG_INF = -999999;

    public AlphaBeta() {
        evaluator = new CountingEvaluator();
        searchDepth = DefaultDepth;
    }

    public AlphaBeta(OthelloEvaluator eval) {
        evaluator = eval;
        searchDepth = DefaultDepth;
    }

    public AlphaBeta(OthelloEvaluator eval, int depth) {
        evaluator = eval;
        searchDepth = depth;
    }

    public void setEvaluator(OthelloEvaluator eval) {
        evaluator = eval;
    }

    public void setSearchDepth(int depth) {
        searchDepth = depth;
    }

    public void setTimeLimit(long timeLimit, long startTime) {
        this.timeLimit = timeLimit;
        this.startTime = startTime;
        abort = false;
    }

	public OthelloAction evaluate(OthelloPosition pos) {
		maxValue(pos, NEG_INF, INF, 0);

		// Debugging
		//System.out.println("search depth: " + searchDepth + ", nodes: " + nodes);

		if (abort) {
			return null;
		} else {
			return bestMove;
		}
	}

	/**
	 * Given an <code>OthelloPosition</code>, returns the max value of its
	 * children and updates the best move. If no children are found or the
	 * depth limit is reached, the value of the <code>OthelloPosition</code>
	 * is evaluated and returned instead.
	 */
	private int maxValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
		timeCheck();
		if (abort) {
			return 0;
		} else if (currentSearchDepth == searchDepth || pos.isTerminalState()) {
			return evaluator.evaluate(pos);
		}

		LinkedList<OthelloAction> moves = pos.getMoves();

		int value = NEG_INF;
		OthelloAction bestMove = null;

        for (OthelloAction move : moves) {
            try {
                OthelloPosition newPos = pos.makeMove(move);
                //newPos.illustrate(); // Debugging

				int childValue = minValue(newPos, a, b, currentSearchDepth + 1);
				if (childValue > value) {
					bestMove = move;
					value = childValue;
				}

                a = max(a, value);
                if (a >= b) {
                    break;
                }
            } catch (IllegalMoveException e) {
                System.err.println("Illegal move!");
            }
        }

		this.bestMove = bestMove;
		return value;
	}

	/**
	 * Given an <code>OthelloPosition</code>, returns the minimum value of its
	 * children and updates the best move. If no children are found or the
	 * depth limit is reached, the value of the <code>OthelloPosition</code>
	 * is evaluated and returned instead.
	 */
	private int minValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
		timeCheck();
		if (abort) {
			return 0;
		} else if (currentSearchDepth == searchDepth || pos.isTerminalState()) {
			return evaluator.evaluate(pos);
		}

		LinkedList<OthelloAction> moves = pos.getMoves();

		int value = INF;
		OthelloAction bestMove = null;

        for (OthelloAction move : moves) {
            try {
                OthelloPosition newPos = pos.makeMove(move);
                //newPos.illustrate(); // Debugging

                int childValue = maxValue(newPos, a, b, currentSearchDepth + 1);
                if (childValue < value) {
                    bestMove = move;
                    value = childValue;
                }

				b = min(b, value);
				if (a >= b) {
					break;
				}
			} catch (IllegalMoveException e) {
				System.err.println("Illegal move!");
			}
		}

		this.bestMove = bestMove;
		return value;
	}

	/**
	 * Checks the time in comparison to the time limit once every 1024 nodes (to
	 * preserve performance). Sets abort to true if the time limit has been reached.
	 */
	private void timeCheck() {
		nodes++;
		if (nodes == NODE_INTERVAL) {
			nodes = 0;
			if (System.nanoTime() - startTime >= timeLimit) {
				abort = true;
			}
		}
	}
}
