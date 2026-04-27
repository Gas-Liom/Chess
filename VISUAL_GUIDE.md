# Chess Game Visual Guide

## Game Window Layout

```
┌────────────────────────────────────────┐
│        Chess Game Window               │
├────────────────────────────────────────┤
│  a    b    c    d    e    f    g    h  │
│┌────┬────┬────┬────┬────┬────┬────┬────┐│
││ ♜ │ ♞ │ ♝ │ ♛ │ ♚ │ ♝ │ ♞ │ ♜ ││ 8
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││ ♟ │ ♟ │ ♟ │ ♟ │ ♟ │ ♟ │ ♟ │ ♟ ││ 7
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││    │    │    │    │    │    │    │    ││ 6
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││    │    │    │    │    │    │    │    ││ 5
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││    │    │    │    │    │    │    │    ││ 4
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││    │    │    │    │    │    │    │    ││ 3
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││ ♙ │ ♙ │ ♙ │ ♙ │ ♙ │ ♙ │ ♙ │ ♙ ││ 2
│├────┼────┼────┼────┼────┼────┼────┼────┤│
││ ♖ │ ♘ │ ♗ │ ♕ │ ♔ │ ♗ │ ♘ │ ♖ ││ 1
│└────┴────┴────┴────┴────┴────┴────┴────┘│
└────────────────────────────────────────┘
```

## Piece Symbols

- **White Pieces** (outlined): ♔ ♕ ♖ ♗ ♘ ♙
  - King: ♔
  - Queen: ♕
  - Rook: ♖
  - Bishop: ♗
  - Knight: ♘
  - Pawn: ♙

- **Black Pieces** (solid): ♚ ♛ ♜ ♝ ♞ ♟
  - King: ♚
  - Queen: ♛
  - Rook: ♜
  - Bishop: ♝
  - Knight: ♞
  - Pawn: ♟

## Color Scheme

- **Light Squares**: Beige (RGB: 240, 217, 181)
- **Dark Squares**: Brown (RGB: 181, 136, 99)
- **Selected Square**: Yellow-Green (RGB: 186, 202, 68)
- **Valid Moves**: Green dots with transparency

## Interactive Features

1. **When you click on a piece**:
   - The square highlights in yellow-green
   - Green dots appear on all valid destination squares

2. **When you move a piece**:
   - The piece jumps to the new position
   - The turn switches to the other player
   - The highlights disappear

3. **Special moves shown**:
   - Castling (King moving 2 squares toward Rook)
   - Pawn capturing diagonally
   - Pawn moving 2 squares from start position

## Window Size

- Total size: 640 × 640 pixels
- Each square: 80 × 80 pixels
- Piece symbols: Large and easy to see
- Board coordinates labeled on edges
