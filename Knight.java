public class Knight extends Piece {
    
    public Knight(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }
    
    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - x);
        int dy = Math.abs(newY - y);
        
        // Knight moves in L-shape: 2 squares in one direction, 1 in perpendicular
        if ((dx == 2 && dy == 1) || (dx == 1 && dy == 2)) {
            // Check destination
            if (board[newX][newY] == null || board[newX][newY].isWhite() != isWhite) {
                return true;
            }
        }
        
        return false;
    }
    
    @Override
    public String getType() {
        return "Knight";
    }
}
