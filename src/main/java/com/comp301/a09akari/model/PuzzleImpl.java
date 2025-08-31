package com.comp301.a09akari.model;

public class PuzzleImpl implements Puzzle {

  private int[][] board;

  public PuzzleImpl(int[][] board) {
    this.board = board;
  }

  /** Getter method for the width of the puzzle (i.e. the number of columns it has) */
  @Override
  public int getWidth() {
    return board[0].length;
  }

  /** Getter method for the height of the puzzle (i.e. the number of rows it has) */
  @Override
  public int getHeight() {
    return board.length;
  }

  /**
   * Getter method for the type of the cell located at row r, column c. Throws an IndexOutOfBounds
   * exception if r or c is out of bounds
   *
   * @param r
   * @param c
   */
  @Override
  public CellType getCellType(int r, int c) {
    if (r < 0 || r >= getHeight() || c < 0 || c >= getWidth()) {
      throw new IndexOutOfBoundsException("Index is out of bounds for getCellType");
    }
    int cell = board[r][c];
    if (cell < 5) {
      return CellType.CLUE;
    } else if (cell == 5) {
      return CellType.WALL;
    } else {
      return CellType.CORRIDOR;
    }
  }

  /**
   * Getter method for the clue number of the cell located at row r, column c. Throws an
   * IndexOutOfBounds exception if r or c is out of bounds, or an IllegalArgumentException if the
   * cell is not type CLUE
   *
   * @param r
   * @param c
   */
  @Override
  public int getClue(int r, int c) {
    if (getCellType(r, c) == CellType.CLUE) {
      return board[r][c];
    } else {
      throw new IllegalArgumentException("Cell is not of type clue");
    }
  }
}
