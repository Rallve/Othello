import static java.lang.Math.max;
import static java.lang.Math.min;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * This is where you implement the alpha-beta algorithm.
 * See <code>OthelloAlgorithm</code> for details
 * 
 * @author Henrik Bj&ouml;rklund
 *
 */
public class AlphaBeta implements OthelloAlgorithm {
	protected int searchDepth;
	protected static final int DefaultDepth = 7;
	protected OthelloEvaluator evaluator;

	protected final int NODE_INTERVAL = 1024;
	private long timeLimit;
	private long startTime;
	private int nodes;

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
	}

	// Perhaps change the algo to return int rather than OthelloAction for performance improvements.
	public OthelloAction evaluate(OthelloPosition pos) {
		// TODO: implement the alpha-beta algorithm
		OthelloAction bestMove = maxValue(pos, -9999, 9999, 0);

		System.out.println("Search depth: " + searchDepth);
		System.out.println("Value in bestMove: " + bestMove.getValue() + "\n");

		return bestMove;
	}

	/*
	Tries to find the *highest minimum* value of its child moves. In other words, only the highest
	value is kept after calling minValue() on all its child moves.

	If the currently highest value is higher than the value of an earlier sibling node (and thus
	also the current value of the parent node), then the rest of the child moves are discarded, since
	the parent only wants the lowest value of its children.
	*/
	private OthelloAction maxValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
		nodes++;
		if (nodes == NODE_INTERVAL) {
			nodes = 0;
			if (System.nanoTime() - startTime >= timeLimit) {
				return 0;
			}
		}

		LinkedList<OthelloAction> moves = pos.getMoves();

		if (currentSearchDepth == searchDepth || (moves.size() == 1 && moves.getFirst().isPassMove())) {
			OthelloAction action = moves.getFirst();
			action.setValue(evaluator.evaluate(pos));
			return action;
		}

		int value = -9999; // Use a global constant instead
		OthelloAction bestMove = null;

		ArrayList<Integer> values = null;
		if (currentSearchDepth == 0) {
			values = new ArrayList<>();
		}

		for (OthelloAction move : moves) {
			try {
				OthelloPosition newPos = pos.makeMove(move);

				move.setValue(minValue(newPos, a, b, currentSearchDepth + 1).getValue());
				a = max(a, value);

				if (move.getValue() > value) {
					bestMove = move;
					value = move.getValue();
				}

				// Debugging
				if (currentSearchDepth == 0) {
					values.add(move.getValue());
				}

				if (a >= b) {
					break;
				}
			} catch (IllegalMoveException e) {
				System.err.println("Illegal move!");
			}
		}

		if (currentSearchDepth == 0) {
			System.out.println(values);
		}
		return bestMove;
	}

	private OthelloAction minValue(OthelloPosition pos, int a, int b, int currentSearchDepth) {
		nodes++;
		if (nodes == NODE_INTERVAL) {
			nodes = 0;
			if (System.nanoTime() - startTime >= timeLimit) {
				return 0;
			}
		}

		LinkedList<OthelloAction> moves = pos.getMoves();

		if (currentSearchDepth == searchDepth || (moves.size() == 1 && moves.getFirst().isPassMove())) {
			OthelloAction action = moves.getFirst();
			action.setValue(evaluator.evaluate(pos));
			return action;
		}

		int value = 9999;
		OthelloAction bestMove = null;

		for (OthelloAction move : moves) {
			try {
				OthelloPosition newPos = pos.makeMove(move);

				move.setValue(maxValue(newPos, a, b, currentSearchDepth + 1).getValue());
				b = min(b, value);

				if (move.getValue() < value) {
					bestMove = move;
					value = move.getValue();
				}

				if (a >= b) {
					break;
				}
			} catch (IllegalMoveException e) {
				System.err.println("Illegal move!");
			}
		}

		return bestMove;
	}
}