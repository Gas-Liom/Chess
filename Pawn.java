public class Pawn extends Piece {
    
    public Pawn(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int direction = isWhite ? -1 : 1;
        int dx = newX - x;
        int dy = newY - y;
        
        // Move forward one square
        if (dx == 0 && dy == direction && board[newX][newY] == null) {
            return true;
        }
        
        // Move forward two squares from starting position
        if (dx == 0 && dy == 2 * direction && !hasMoved && 
            board[newX][newY] == null && board[x][y + direction] == null) {
            return true;
        }
        
        // Capture diagonally
        if (Math.abs(dx) == 1 && dy == direction && 
            board[newX][newY] != null && 
            board[newX][newY].isWhite() != isWhite) {
            return true;
        }
        
        return false;
    }
    
    @Override
    public String getType() {
        return "Pawn";
    }
}
