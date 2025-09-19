
import static java.lang.Math.max;
import static java.lang.Math.min;
import java.util.ArrayList;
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

    // Perhaps change the algo to return int rather than OthelloAction for performance improvements.
    // Should probably add a win condition, or else it is going to keep searching until the time
    // limit is reached, even if there are no more moves left.
    public OthelloAction evaluate(OthelloPosition pos) {
        startTime = System.nanoTime();
        maxValue(pos, -9999, 9999, 0);

        if (abort) {
            return null;
        } else {
            //System.out.println("Search depth: " + searchDepth);
            //System.out.println("Value in bestMove: " + bestMove.getValue() + "\n");
            return bestMove;
        }
    }

    /*
	Tries to find the *highest minimum* value of its child moves. In other words, only the highest
	value is kept after calling minValue() on all its child moves.

	If the currently highest value is higher than the value of an earlier sibling node (and thus
	also the current value of the parent node), then the rest of the child moves are discarded, since
	the parent only wants the lowest value of its children.
     */
    private int maxValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
        timeCheck();
        if (abort) {
            return 0;
        } else if (currentSearchDepth == searchDepth) {
            return evaluator.evaluate(pos);
        }

        LinkedList<OthelloAction> moves = pos.getMoves();

        int value = -9999; // Use a global constant instead
        OthelloAction bestMove = null;

        ArrayList<Integer> values = null;
        if (currentSearchDepth == 0) {
            values = new ArrayList<>();
        }

        for (OthelloAction move : moves) {
            try {
                OthelloPosition newPos = pos.makeMove(move);
                //newPos.illustrate(); // Debugging

                int childValue = minValue(newPos, a, b, currentSearchDepth + 1);
                if (childValue > value) {
                    bestMove = move;
                    value = childValue;
                }

                // Debugging
                if (currentSearchDepth == 0) {
                    values.add(childValue);
                }

                a = max(a, value);
                if (a >= b) {
                    break;
                }
            } catch (IllegalMoveException e) {
                System.err.println("Illegal move!");
            }
        }

        if (currentSearchDepth == 0) {
            //System.out.println(values);
        }
        assert bestMove != null;
        bestMove.setValue(value);
        this.bestMove = bestMove;
        return value;
    }

    private int minValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
        timeCheck();
        if (abort) {
            return 0;
        } else if (currentSearchDepth == searchDepth) {
            return evaluator.evaluate(pos);
        }

        LinkedList<OthelloAction> moves = pos.getMoves();

        int value = 9999;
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
        assert bestMove != null;
        bestMove.setValue(value);
        this.bestMove = bestMove;
        return value;
    }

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
