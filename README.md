# Tic-Tac-Toe Console

A two-player Tic-Tac-Toe game for the terminal, written in plain Java.

## Features

- Two players take turns on a 3x3 board
- Detects wins on rows, columns and both diagonals
- Detects draws
- Rejects occupied cells, out-of-range moves and non-numeric input without crashing

## How to Run

```bash
javac src/*.java
java -cp src TicTacToe
```

Enter each move as `row column`, for example `1 2`.

## Example

```
  0   1   2
0 X | O | O
 ---+---+---
1   | X |
 ---+---+---
2   |   | X
Player X wins!
```

## Run the Tests

```bash
java -cp src BoardTest
```

## Project Structure

| File | Responsibility |
|---|---|
| `Board.java` | Board state and game rules |
| `TicTacToe.java` | Game loop and player input |
| `BoardTest.java` | PASS/FAIL tests for `Board` |

## Complexity

For an n x n board, `hasWon` and `isFull` take O(n²) time in the worst case, and `placeMove` takes O(1).

## What I Learned

- Keeping a 2D array private inside a class, so every move goes through validation
- Checking bounds before reading a cell to avoid `ArrayIndexOutOfBoundsException`
- Reading whole lines and parsing them, which is safer than `nextInt()` for bad input
- Checking the board as well as the result: one of my tests printed `true` for the wrong reason
