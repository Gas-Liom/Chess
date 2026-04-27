# Java Chess Game

A fully functional chess game built in Java with Swing GUI.

## Features

- **Complete Chess Rules Implementation**
  - All piece movements (King, Queen, Rook, Bishop, Knight, Pawn)
  - Castling (both kingside and queenside)
  - Pawn promotion (automatically promotes to Queen)
  - Check and Checkmate detection
  - Stalemate detection
  - Move validation (prevents moving into check)

- **Graphical User Interface**
  - Beautiful chessboard with alternating colors
  - Unicode chess piece symbols
  - Visual highlighting of selected pieces
  - Valid move indicators (green dots)
  - Board coordinates (a-h, 1-8)

## How to Run

### Compile:
```bash
javac *.java
```

### Run:
```bash
java ChessGame
```

## How to Play

1. **Select a Piece**: Click on any piece of your color (white starts first)
2. **View Valid Moves**: Green dots will appear showing where the piece can move
3. **Move the Piece**: Click on a highlighted square to move there
4. **Deselect**: Click on another piece of your color to select it instead
5. **Turns**: The game alternates between white and black automatically

## Game Rules

- White always moves first
- You cannot move if it would put your own king in check
- The game ends when:
  - **Checkmate**: One player's king is in check and has no legal moves
  - **Stalemate**: The current player has no legal moves but is not in check

## File Structure

- `Piece.java` - Abstract base class for all chess pieces
- `King.java` - King piece with castling support
- `Queen.java` - Queen piece (rook + bishop movement)
- `Rook.java` - Rook piece (horizontal/vertical)
- `Bishop.java` - Bishop piece (diagonal)
- `Knight.java` - Knight piece (L-shaped)
- `Pawn.java` - Pawn piece with special moves
- `ChessBoard.java` - Game logic and board state management
- `ChessGame.java` - Main GUI and event handling

## Technical Details

- Built with Java Swing for the GUI
- Object-oriented design with inheritance
- Event-driven architecture
- Implements all standard chess rules
- 8x8 board representation

## Controls

- **Left Click**: Select/Move pieces
- After checkmate or stalemate, the game automatically resets

Enjoy your game of chess!
