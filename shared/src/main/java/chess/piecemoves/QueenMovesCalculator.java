package chess.piecemoves;

import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPosition;
import chess.ChessPiece;

import java.util.*;

public class QueenMovesCalculator implements MoveCalculator{
    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPosition myPosition, ChessPiece piece) {
        List<ChessMove> moves = new ArrayList<>();

        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),+1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),+1, -1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),-1, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),-1, -1, board, piece));

        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),+1, +0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),-1, +0, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),+0, +1, board, piece));
        moves.addAll(MoveCalculator.contInThisDir(myPosition.getRow(), myPosition.getColumn(),+0, -1, board, piece));

        return moves;
    }
}
