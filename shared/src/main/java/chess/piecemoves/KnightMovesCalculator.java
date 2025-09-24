package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPosition;
import chess.ChessPiece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class KnightMovesCalculator implements MoveCalculator{
    private static final int[][] KNIGHT_OFFSET = {
            {+1, +2}, {+1, -2}, {-1, +2}, {-1, -2},
            {+2, +1}, {+2, -1}, {-2, +1}, {-2, -1}
    };

    public static boolean notBlocked(int row, int col, ChessPiece piece, ChessBoard board) {
        ChessPiece test = board.getPiece(new ChessPosition(row, col));

        if (test == null) {
            return true;
        } else if (!test.getTeamColor().equals(piece.getTeamColor())) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean inBounds(int row, int col) {
        return row <=8 && row > 0 && col <=8 && col > 0;
    }

    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPosition myPosition, ChessPiece piece) {
        List<ChessMove> moves = new ArrayList<>();

        for (int[] i : KNIGHT_OFFSET) {
            int r1 = myPosition.getRow() + i[0];
            int c1 = myPosition.getColumn() + i[1];

            if (inBounds(r1, c1) && notBlocked(r1, c1, piece, board)) {
                moves.add(new ChessMove(myPosition, new ChessPosition(r1, c1), null));
            }
        }
        return moves;
    }
}
