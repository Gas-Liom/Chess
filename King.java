public class King extends Piece {
    
    public King(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - x);
        int dy = Math.abs(newY - y);
        
        // Normal king move: one square in any direction
        if (dx <= 1 && dy <= 1 && (dx != 0 || dy != 0)) {
            if (board[newX][newY] == null || board[newX][newY].isWhite() != isWhite) {
                return true;
            }
        }
        
        // Castling
        if (!hasMoved && dy == 0 && dx == 2) {
            // Kingside castling
            if (newX == 6 && board[7][y] instanceof Rook && !board[7][y].hasMoved()) {
                if (board[5][y] == null && board[6][y] == null) {
                    return true;
                }
            }
            // Queenside castling
            if (newX == 2 && board[0][y] instanceof Rook && !board[0][y].hasMoved()) {
                if (board[1][y] == null && board[2][y] == null && board[3][y] == null) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    @Override
    public String getType() {
        return "King";
    }
}
