public class ChessBoard {
    private Piece[][] board;
    private boolean whiteTurn;
    private King whiteKing;
    private King blackKing;
    
    public ChessBoard() {
        board = new Piece[8][8];
        whiteTurn = true;
        initializeBoard();
    }
    
    private void initializeBoard() {
        // Place pawns
        for (int i = 0; i < 8; i++) {
            board[i][1] = new Pawn(i, 1, false);
            board[i][6] = new Pawn(i, 6, true);
        }
        
        // Place rooks
        board[0][0] = new Rook(0, 0, false);
        board[7][0] = new Rook(7, 0, false);
        board[0][7] = new Rook(0, 7, true);
        board[7][7] = new Rook(7, 7, true);
        
        // Place knights
        board[1][0] = new Knight(1, 0, false);
        board[6][0] = new Knight(6, 0, false);
        board[1][7] = new Knight(1, 7, true);
        board[6][7] = new Knight(6, 7, true);
        
        // Place bishops
        board[2][0] = new Bishop(2, 0, false);
        board[5][0] = new Bishop(5, 0, false);
        board[2][7] = new Bishop(2, 7, true);
        board[5][7] = new Bishop(5, 7, true);
        
        // Place queens
        board[3][0] = new Queen(3, 0, false);
        board[3][7] = new Queen(3, 7, true);
        
        // Place kings
        blackKing = new King(4, 0, false);
        whiteKing = new King(4, 7, true);
        board[4][0] = blackKing;
        board[4][7] = whiteKing;
    }
    
    public Piece getPiece(int x, int y) {
        if (x >= 0 && x < 8 && y >= 0 && y < 8) {
            return board[x][y];
        }
        return null;
    }
    
    public boolean isWhiteTurn() {
        return whiteTurn;
    }
    
    public boolean movePiece(int fromX, int fromY, int toX, int toY) {
        Piece piece = board[fromX][fromY];
        
        if (piece == null || piece.isWhite() != whiteTurn) {
            return false;
        }
        
        if (!piece.isValidMove(toX, toY, board)) {
            return false;
        }
        
        // Simulate the move to check if it leaves the king in check
        Piece capturedPiece = board[toX][toY];
        board[toX][toY] = piece;
        board[fromX][fromY] = null;
        int oldX = piece.getX();
        int oldY = piece.getY();
        piece.setPosition(toX, toY);
        
        King king = whiteTurn ? whiteKing : blackKing;
        boolean inCheck = isKingInCheck(king);
        
        // Undo the move
        board[fromX][fromY] = piece;
        board[toX][toY] = capturedPiece;
        piece.setPosition(oldX, oldY);
        
        if (inCheck) {
            return false;
        }
        
        // Execute the actual move
        board[toX][toY] = piece;
        board[fromX][fromY] = null;
        piece.setPosition(toX, toY);
        
        // Handle castling - move the rook
        if (piece instanceof King && Math.abs(toX - fromX) == 2) {
            if (toX == 6) { // Kingside
                Piece rook = board[7][toY];
                board[5][toY] = rook;
                board[7][toY] = null;
                rook.setPosition(5, toY);
            } else if (toX == 2) { // Queenside
                Piece rook = board[0][toY];
                board[3][toY] = rook;
                board[0][toY] = null;
                rook.setPosition(3, toY);
            }
        }
        
        // Handle pawn promotion
        if (piece instanceof Pawn && (toY == 0 || toY == 7)) {
            board[toX][toY] = new Queen(toX, toY, piece.isWhite());
        }
        
        whiteTurn = !whiteTurn;
        return true;
    }
    
    private boolean isKingInCheck(King king) {
        int kingX = king.getX();
        int kingY = king.getY();
        
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board[x][y];
                if (piece != null && piece.isWhite() != king.isWhite()) {
                    if (piece.isValidMove(kingX, kingY, board)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean isCheckmate() {
        King king = whiteTurn ? whiteKing : blackKing;
        
        if (!isKingInCheck(king)) {
            return false;
        }
        
        // Try all possible moves for the current player
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board[x][y];
                if (piece != null && piece.isWhite() == whiteTurn) {
                    for (int newX = 0; newX < 8; newX++) {
                        for (int newY = 0; newY < 8; newY++) {
                            if (piece.isValidMove(newX, newY, board)) {
                                // Simulate move
                                Piece captured = board[newX][newY];
                                board[newX][newY] = piece;
                                board[x][y] = null;
                                int oldX = piece.getX();
                                int oldY = piece.getY();
                                piece.setPosition(newX, newY);
                                
                                boolean stillInCheck = isKingInCheck(king);
                                
                                // Undo move
                                board[x][y] = piece;
                                board[newX][newY] = captured;
                                piece.setPosition(oldX, oldY);
                                
                                if (!stillInCheck) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public boolean isStalemate() {
        King king = whiteTurn ? whiteKing : blackKing;
        
        if (isKingInCheck(king)) {
            return false;
        }
        
        // Try all possible moves for the current player
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board[x][y];
                if (piece != null && piece.isWhite() == whiteTurn) {
                    for (int newX = 0; newX < 8; newX++) {
                        for (int newY = 0; newY < 8; newY++) {
                            if (piece.isValidMove(newX, newY, board)) {
                                // Simulate move
                                Piece captured = board[newX][newY];
                                board[newX][newY] = piece;
                                board[x][y] = null;
                                int oldX = piece.getX();
                                int oldY = piece.getY();
                                piece.setPosition(newX, newY);
                                
                                boolean inCheck = isKingInCheck(king);
                                
                                // Undo move
                                board[x][y] = piece;
                                board[newX][newY] = captured;
                                piece.setPosition(oldX, oldY);
                                
                                if (!inCheck) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
