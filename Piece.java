import java.awt.image.BufferedImage;

public abstract class Piece {
    protected int x, y;
    protected boolean isWhite;
    protected BufferedImage image;
    protected boolean hasMoved = false;
    
    public Piece(int x, int y, boolean isWhite) {
        this.x = x;
        this.y = y;
        this.isWhite = isWhite;
    }
    
    public abstract boolean isValidMove(int newX, int newY, Piece[][] board);
    
    public abstract String getType();
    
    public int getX() { return x; }
    public int getY() { return y; }
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.hasMoved = true;
    }
    public boolean isWhite() { return isWhite; }
    public BufferedImage getImage() { return image; }
    public boolean hasMoved() { return hasMoved; }
    
    protected boolean isPathClear(int newX, int newY, Piece[][] board) {
        int dx = Integer.signum(newX - x);
        int dy = Integer.signum(newY - y);
        int currentX = x + dx;
        int currentY = y + dy;
        
        while (currentX != newX || currentY != newY) {
            if (board[currentX][currentY] != null) {
                return false;
            }
            currentX += dx;
            currentY += dy;
        }
        return true;
    }
}
