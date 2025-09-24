package chess.piecemoves;

import chess.*;
import chess.ChessBoard;
import chess.ChessMove;
import chess.ChessPosition;
import chess.ChessPiece;

import java.util.*;

public class PawnMovesCalculator implements MoveCalculator{
    //returns true only if there is no piece (enemy or same) in position
    public static boolean isBlocked(int row, int col, ChessPiece piece, ChessBoard board) {
        ChessPiece test = board.getPiece(new ChessPosition(row, col));

        if (test == null) {
            return false;
        }else {
            return true;
        }
    }

    public static boolean inBounds(int row, int col) {
        return row <= 8 && row > 0 && col <=8 && col > 0;
    }

    public static boolean isEnemy(int row, int col, ChessPiece piece, ChessBoard board) {

        ChessPiece test = board.getPiece(new ChessPosition(row, col));
        if (test == null) {
            return false;
        } else if (!board.getPiece(new ChessPosition(row, col)).getTeamColor().equals((piece.getTeamColor()))) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Collection<ChessMove> calculate(ChessBoard board, ChessPosition myPosition, ChessPiece piece) {
        List<ChessMove> moves = new ArrayList<>();
        int r = myPosition.getRow();
        int c = myPosition.getColumn();


        //start with doing the white pieces
        if (piece.getTeamColor() == ChessGame.TeamColor.WHITE) {
            int r1 = r + 1;
            ChessPiece test = board.getPiece(new ChessPosition(r1, c));

            if (test == null && inBounds(r1, c) && !isBlocked(r1, c, piece, board)) {
                if (r1 == 8) {
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.QUEEN));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.KNIGHT));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.ROOK));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.BISHOP));
                } else {
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), null));

                    int r2 = r1 + 1;
                    //ChessPiece test2 = board.getPiece(new ChessPosition(r2, c));
                    if (r == 2 && inBounds(r2, c) && !isBlocked(r2, c, piece, board)) {
                        moves.add(new ChessMove(myPosition, new ChessPosition(r2, c), null));
                    }
                }
            }
                int rDiagR = r + 1;
                int cDiagR = c + 1;
                int rDiagL = r + 1;
                int cDiagL = c - 1;

                if (inBounds(rDiagR, cDiagR)) {
                    if (isEnemy(rDiagR,cDiagR, piece, board)) {
                        if (rDiagR == 8) {
                            moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.QUEEN));
                            moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.KNIGHT));
                            moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.ROOK));
                            moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.BISHOP));
                        } else {
                            moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), null));
                        }
                    }
                }
            if (inBounds(rDiagL, cDiagL)) {
                if (isEnemy(rDiagL,cDiagL, piece, board)) {
                    if (rDiagR == 8) {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.QUEEN));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.KNIGHT));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.ROOK));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.BISHOP));
                    } else {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), null));
                    }
                }
            }

        }
        //end of white moves
        if (piece.getTeamColor() == ChessGame.TeamColor.BLACK) {
            int r1 = r - 1;
            ChessPiece test = board.getPiece(new ChessPosition(r1, c));

            if (test == null && inBounds(r1, c) && !isBlocked(r1, c, piece, board)) {
                if (r1 == 1) {
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.QUEEN));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.KNIGHT));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.ROOK));
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.BISHOP));
                } else {
                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), null));

                    int r2 = r1 - 1;
                    //ChessPiece test2 = board.getPiece(new ChessPosition(r2, c));
                    if (r == 7 && inBounds(r2, c) && !isBlocked(r2, c, piece, board)) {
                        moves.add(new ChessMove(myPosition, new ChessPosition(r2, c), null));
                    }
                }
            }
            int rDiagR = r - 1;
            int cDiagR = c + 1;
            int rDiagL = r - 1;
            int cDiagL = c - 1;

            if (inBounds(rDiagR, cDiagR)) {
                if (isEnemy(rDiagR,cDiagR, piece, board) && inBounds(rDiagR, cDiagR)) {
                    if (rDiagR == 1) {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.QUEEN));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.KNIGHT));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.ROOK));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.BISHOP));
                    } else {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), null));
                    }
                }
            }
            if (inBounds(rDiagL, cDiagL)) {
                if (isEnemy(rDiagL,cDiagL, piece, board) && inBounds(rDiagL, cDiagL)) {
                    if (rDiagR == 1) {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.QUEEN));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.KNIGHT));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.ROOK));
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.BISHOP));
                    } else {
                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), null));
                    }
                }
            }

        }
//start with doing the white pieces
//        if (piece.getTeamColor() == ChessGame.TeamColor.BLACK) {
//            int r1 = r - 1;
//            //ChessPiece test = board.getPiece(new ChessPosition(r1, c));
//
//            if (inBounds(r1, c) && !isBlocked(r1, c, piece, board)) {
//                if (r1 == 1) {
//                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.QUEEN));
//                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.KNIGHT));
//                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.ROOK));
//                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), ChessPiece.PieceType.BISHOP));
//                } else {
//                    moves.add(new ChessMove(myPosition, new ChessPosition(r1, c), null));
//
//                    int r2 = r1 - 1;
//                    //ChessPiece test2 = board.getPiece(new ChessPosition(r2, c));
//                    if (r == 7 && inBounds(r2, c)) {
//                        moves.add(new ChessMove(myPosition, new ChessPosition(r2, c), null));
//                    }
//                }
//            }
//            int rDiagR = r - 1;
//            int cDiagR = c - 1;
//            int rDiagL = r - 1;
//            int cDiagL = c + 1;
//
//            if (inBounds(r-1, c-1)) {
//                if (isEnemy(r-1, c-1, piece, board)) {
//                    if (rDiagR == 1) {
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.QUEEN));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.KNIGHT));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.ROOK));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), ChessPiece.PieceType.BISHOP));
//                    } else {
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagR, cDiagR), null));
//                    }
//                }
//            }
//
//            if (inBounds(rDiagL, cDiagR)) {
//
//                if (isEnemy(rDiagL, cDiagL, piece, board)) {
//                    if (rDiagR == 1) {
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.QUEEN));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.KNIGHT));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.ROOK));
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), ChessPiece.PieceType.BISHOP));
//                    } else {
//                        moves.add(new ChessMove(myPosition, new ChessPosition(rDiagL, cDiagL), null));
//                    }
//
//                }
//            }
//        }
//        //end of black moves

        return moves;
    }
}
