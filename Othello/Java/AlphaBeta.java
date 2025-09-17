import static java.lang.Math.max;
import static java.lang.Math.min;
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
		//Här sätts searchdepth, vi ska ändra detta till IDS
		searchDepth = depth;
	}

	public void setEvaluator(OthelloEvaluator eval) {
		evaluator = eval;
	}

	public void setSearchDepth(int depth) {
		searchDepth = depth;
	}

	// Update this to take searchDepth into consideration.
	public OthelloAction evaluate(OthelloPosition pos) {
		// TODO: implement the alpha-beta algorithm
		OthelloAction bestMove = new OthelloAction(-1, -1, true);

		maxValue(pos, -9999, 9999, bestMove, 0);
		
		return bestMove;
	}

	/*
	Tries to find the *highest minimum* value of its child moves. In other words, only the highest
	value is kept after calling minValue() on all its child moves.

	If the currently highest value is higher than the value of an earlier sibling node (and thus
	also the current value of the parent node), then the rest of the child moves are discarded, since
	the parent only wants the lowest value of its children.
	*/
	private int maxValue(OthelloPosition pos, int a, int b, OthelloAction bestMove, int currentSearchDepth) {
		LinkedList<OthelloAction> moves = pos.getMoves();
		pos.illustrate();
		if (moves.isEmpty() || currentSearchDepth == searchDepth) {
			return evaluator.evaluate(pos);
		}

		int value = -9999; // Use a global constant instead

		for (OthelloAction move : moves) {
			try {
				OthelloPosition newPos = pos.makeMove(move);
				value = max(value, minValue(newPos, a, b, bestMove, currentSearchDepth + 1));
				a = max(a, value);

				if (a >= b) {
					break;
				}

				bestMove.setRow(move.getRow());
				bestMove.setColumn(move.getColumn());
				bestMove.setValue(value);
				bestMove.setPassMove(false);

			} catch (IllegalMoveException e) {
				System.err.println("Illegal move!");
			}
		}

		return value;
	}

	private int minValue(OthelloPosition pos, int a, int b, OthelloAction bestMove, int currentSearchDepth) {
		LinkedList<OthelloAction> moves = pos.getMoves();
		pos.illustrate();
		if (moves.isEmpty() || currentSearchDepth == searchDepth) {
			return evaluator.evaluate(pos);
		}

		int value = 9999;

		for (OthelloAction move : moves) {
			try {
				OthelloPosition newPos = pos.makeMove(move);
				value = min(value, maxValue(newPos, a, b, bestMove, currentSearchDepth + 1));
				b = min(b, value);

				if (a >= b) {
					break;
				}

				bestMove.setRow(move.getRow());
				bestMove.setColumn(move.getColumn());
				bestMove.setValue(value);
				bestMove.setPassMove(false);

			} catch (IllegalMoveException e) {
				System.err.println("Illegal move!");
			}
		}

		return value;
	}
}