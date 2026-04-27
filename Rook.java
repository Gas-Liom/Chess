public class Rook extends Piece {
    
    public Rook(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        // Must move horizontally or vertically
        if (x != newX && y != newY) {
            return false;
        }
        
        // Check if path is clear
        if (!isPathClear(newX, newY, board)) {
            return false;
        }
        
        // Check destination
        if (board[newX][newY] == null || board[newX][newY].isWhite() != isWhite) {
            return true;
        }
        
        return false;
    }
    
    @Override
    public String getType() {
        return "Rook";
    }
}
