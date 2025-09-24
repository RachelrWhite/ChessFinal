package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPosition;
import chess.ChessPiece;

import java.util.*;

public interface MoveCalculator {


    //lets hit all those helper functions

    //returns true even if enemy piece in position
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

    public static boolean isEnemy(int row, int col, ChessPiece piece, ChessBoard board) {
        ChessPiece test = board.getPiece(new ChessPosition(row, col));
        if (!test.getTeamColor().equals(piece.getTeamColor())) {
            return true;
        } else {
            return false;
        }
    }

    Collection<ChessMove> calculate(ChessBoard board, ChessPosition myPosition, ChessPiece piece);

    static Collection<ChessMove> contInThisDir(int rowPos, int colPos, int rowDir, int colDir, ChessBoard board, ChessPiece piece) {
        List<ChessMove> moves = new ArrayList<>();
        int r = rowPos + rowDir;
        int c = colPos + colDir;

        //check to see if position is null
        while (inBounds(r, c) && notBlocked(r, c, piece, board)) {
            ChessPiece test = board.getPiece(new ChessPosition(r, c));

            if (test == null) {
                moves.add(new ChessMove(new ChessPosition(rowPos, colPos), new ChessPosition(r, c), null));
            } else if (isEnemy(r, c, piece, board)) {
                moves.add(new ChessMove(new ChessPosition(rowPos, colPos), new ChessPosition(r, c), null));
                break;
            } else {
                break;
            }
            r += rowDir;
            c += colDir;
        }
        return moves;
    }
}
