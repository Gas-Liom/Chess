public class Queen extends Piece {
    
    public Queen(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - x);
        int dy = Math.abs(newY - y);
        
        // Must move horizontally, vertically, or diagonally
        boolean isHorizontalOrVertical = (x == newX || y == newY);
        boolean isDiagonal = (dx == dy);
        
        if (!isHorizontalOrVertical && !isDiagonal) {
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
        return "Queen";
    }
}
