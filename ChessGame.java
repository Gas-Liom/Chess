import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.font.TextLayout;

public class ChessGame extends JPanel implements MouseListener {
    private ChessBoard chessBoard;
    private int selectedX = -1;
    private int selectedY = -1;
    private final int SQUARE_SIZE = 80;
    private final Color LIGHT_SQUARE = new Color(240, 217, 181);
    private final Color DARK_SQUARE = new Color(181, 136, 99);
    private final Color SELECTED_COLOR = new Color(186, 202, 68);
    private final Color VALID_MOVE_COLOR = new Color(130, 151, 105, 100);
    
    public ChessGame() {
        chessBoard = new ChessBoard();
        setPreferredSize(new Dimension(SQUARE_SIZE * 8, SQUARE_SIZE * 8));
        addMouseListener(this);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw board squares
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Color squareColor = (x + y) % 2 == 0 ? LIGHT_SQUARE : DARK_SQUARE;
                
                // Highlight selected square
                if (x == selectedX && y == selectedY) {
                    squareColor = SELECTED_COLOR;
                }
                
                g2d.setColor(squareColor);
                g2d.fillRect(x * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
            }
        }
        
        // Highlight valid moves
        if (selectedX != -1 && selectedY != -1) {
            Piece selectedPiece = chessBoard.getPiece(selectedX, selectedY);
            if (selectedPiece != null) {
                g2d.setColor(VALID_MOVE_COLOR);
                for (int x = 0; x < 8; x++) {
                    for (int y = 0; y < 8; y++) {
                        if (selectedPiece.isValidMove(x, y, getBoardArray())) {
                            g2d.fillOval(x * SQUARE_SIZE + SQUARE_SIZE / 3, 
                                       y * SQUARE_SIZE + SQUARE_SIZE / 3,
                                       SQUARE_SIZE / 3, SQUARE_SIZE / 3);
                        }
                    }
                }
            }
        }
        
        // Draw pieces
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = chessBoard.getPiece(x, y);
                if (piece != null) {
                    drawPiece(g2d, piece, x, y);
                }
            }
        }
        
        // Draw coordinates
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        for (int i = 0; i < 8; i++) {
            g2d.drawString(String.valueOf((char)('a' + i)), i * SQUARE_SIZE + 5, SQUARE_SIZE * 8 - 5);
            g2d.drawString(String.valueOf(8 - i), 5, i * SQUARE_SIZE + 15);
        }
    }
    
    private void drawPiece(Graphics2D g2d, Piece piece, int x, int y) {
        String symbol = getPieceSymbol(piece);
        g2d.setFont(new Font("Serif", Font.BOLD, 50));
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(symbol);
        int textHeight = fm.getAscent();
        
        g2d.setColor(piece.isWhite() ? Color.WHITE : Color.BLACK);
        g2d.drawString(symbol, 
                      x * SQUARE_SIZE + (SQUARE_SIZE - textWidth) / 2,
                      y * SQUARE_SIZE + (SQUARE_SIZE + textHeight) / 2 - 5);
                      
        // Add border to white pieces for visibility
        if (piece.isWhite()) {
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(1.5f));
            g2d.setFont(new Font("Serif", Font.BOLD, 50));
            TextLayout tl = new TextLayout(symbol, g2d.getFont(), g2d.getFontRenderContext());
            Shape outline = tl.getOutline(null);
            g2d.translate(x * SQUARE_SIZE + (SQUARE_SIZE - textWidth) / 2,
                         y * SQUARE_SIZE + (SQUARE_SIZE + textHeight) / 2 - 5);
            g2d.draw(outline);
            g2d.translate(-(x * SQUARE_SIZE + (SQUARE_SIZE - textWidth) / 2),
                         -(y * SQUARE_SIZE + (SQUARE_SIZE + textHeight) / 2 - 5));
        }
    }
    
    private String getPieceSymbol(Piece piece) {
        String type = piece.getType();
        switch (type) {
            case "King": return "♔";
            case "Queen": return "♕";
            case "Rook": return "♖";
            case "Bishop": return "♗";
            case "Knight": return "♘";
            case "Pawn": return "♙";
            default: return "?";
        }
    }
    
    private Piece[][] getBoardArray() {
        Piece[][] board = new Piece[8][8];
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                board[x][y] = chessBoard.getPiece(x, y);
            }
        }
        return board;
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX() / SQUARE_SIZE;
        int y = e.getY() / SQUARE_SIZE;
        
        if (x < 0 || x >= 8 || y < 0 || y >= 8) {
            return;
        }
        
        if (selectedX == -1) {
            // Select a piece
            Piece piece = chessBoard.getPiece(x, y);
            if (piece != null && piece.isWhite() == chessBoard.isWhiteTurn()) {
                selectedX = x;
                selectedY = y;
            }
        } else {
            // Try to move the piece
            boolean moved = chessBoard.movePiece(selectedX, selectedY, x, y);
            
            if (moved) {
                if (chessBoard.isCheckmate()) {
                    JOptionPane.showMessageDialog(this, 
                        (chessBoard.isWhiteTurn() ? "Black" : "White") + " wins by checkmate!");
                    resetGame();
                } else if (chessBoard.isStalemate()) {
                    JOptionPane.showMessageDialog(this, "Stalemate! Game is a draw.");
                    resetGame();
                }
            } else {
                // If move failed, try selecting a new piece
                Piece piece = chessBoard.getPiece(x, y);
                if (piece != null && piece.isWhite() == chessBoard.isWhiteTurn()) {
                    selectedX = x;
                    selectedY = y;
                } else {
                    selectedX = -1;
                    selectedY = -1;
                }
            }
            
            if (moved) {
                selectedX = -1;
                selectedY = -1;
            }
        }
        
        repaint();
    }
    
    private void resetGame() {
        chessBoard = new ChessBoard();
        selectedX = -1;
        selectedY = -1;
        repaint();
    }
    
    @Override
    public void mousePressed(MouseEvent e) {}
    
    @Override
    public void mouseReleased(MouseEvent e) {}
    
    @Override
    public void mouseEntered(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Chess Game");
            ChessGame game = new ChessGame();
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}
