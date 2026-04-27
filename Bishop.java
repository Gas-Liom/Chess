public class Bishop extends Piece {
    
    public Bishop(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - x);
        int dy = Math.abs(newY - y);
        
        // Must move diagonally
        if (dx != dy) {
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
        return "Bishop";
    }
}
