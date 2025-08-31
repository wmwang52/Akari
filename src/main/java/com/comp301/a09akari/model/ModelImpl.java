package com.comp301.a09akari.model;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model {

  private final List<ModelObserver> observers = new ArrayList<ModelObserver>();
  PuzzleLibrary puzzleLibrary;
  private Puzzle currentPuzzle;
  private int puzzleIndex;
  private int[][] lamps;

  public ModelImpl(PuzzleLibrary library) {
    this.puzzleLibrary = library;
    puzzleIndex = 0;
    currentPuzzle = library.getPuzzle(puzzleIndex);

    int rows = currentPuzzle.getHeight();
    int cols = currentPuzzle.getWidth();
    lamps = new int[rows][cols];
  }

  /**
   * Adds a lamp if one doesn't already exist to the active puzzle in the cell at row r, column c.
   * Throws an IndexOutOfBoundsException if r or c is out of bounds, or an IllegalArgumentException
   * if the cell is not type CORRIDOR
   *
   * @param r
   * @param c
   */
  @Override
  public void addLamp(int r, int c) {
    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for addLamp");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException("Cell is outside of Corridor");
    } else {
      if (lamps[r][c] == 0) {
        lamps[r][c] = 1;
      }
    }
    Notify();
  }

  /**
   * Removes a lamp if one exists from the active puzzle at the cell at row r, column c. Throws an
   * IndexOutOfBoundsException if r or c is out of bounds, or an IllegalArgumentException if the
   * cell is not type CORRIDOR
   *
   * @param r
   * @param c
   */
  @Override
  public void removeLamp(int r, int c) {
    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for removeLamp");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException("Cell is outside of Corridor");
    } else {
      if (lamps[r][c] == 1) {
        lamps[r][c] = 0;
      }
    }
    Notify();
  }

  /**
   * Returns true only if, in the active puzzle, the cell location row r, column c is currently
   * illuminated by a nearby lamp in the same column or row (and which is not blocked by a wall or
   * clue). If the cell itself contains a lamp, this method should also return true. Throws an
   * IndexOutOfBoundsException if r or c is out of bounds, or an IllegalArgumentException if the
   * cell is not type CORRIDOR
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isLit(int r, int c) {

    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for isLit");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException("Cell is not a corridor within isLit");
    } else if (isLamp(r, c)) {
      return true;
    }

    int[] rowDirection = {-1, 1, 0, 0};
    int[] colDirection = {0, 0, -1, 1};

    for (int direction = 0; direction < 4; direction++) {

      int currRow = r + rowDirection[direction];
      int currColumn = c + colDirection[direction];

      while (isValidPosition(currRow, currColumn, currentPuzzle)
          && currentPuzzle.getCellType(currRow, currColumn) == CellType.CORRIDOR) {

        if (isLamp(currRow, currColumn)) {
          return true;
        }
        currRow += rowDirection[direction];
        currColumn += colDirection[direction];
      }
    }

    return false;
  }

  /**
   * Returns true only if, in the active puzzle, the cell at row r, column c contains a user-placed
   * lamp. Throws an IndexOutOfBoundsException if r or c is out of bounds, or an
   * IllegalArgumentException if the cell is not type CORRIDOR
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isLamp(int r, int c) {
    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for isLamp");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException("Cell is outside of Corridor");
    } else {
      return lamps[r][c] == 1;
    }
  }

  /**
   * Returns true only if, in the active puzzle, the cell at row r, column c contains a user-placed
   * lamp that is in direct view of another lamp (i.e. the lamp is illegally placed). Throws an
   * IndexOutOfBoundsException if r or c is out of bounds, or an IllegalArgumentException if the
   * cell does not currently contain a lamp
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isLampIllegal(int r, int c) {
    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for isLamp");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException("Cell is not a corridor within isLampLegal");
    } else if (!isLamp(r, c)) {
      throw new IllegalArgumentException("Cell is not a lamp at this index");
    }

    int[] rowDirection = {-1, 1, 0, 0};
    int[] colDirection = {0, 0, -1, 1};

    for (int direction = 0; direction < 4; direction++) {

      int currRow = r + rowDirection[direction];
      int currColumn = c + colDirection[direction];

      while (isValidPosition(currRow, currColumn, currentPuzzle)
          && currentPuzzle.getCellType(currRow, currColumn) == CellType.CORRIDOR) {

        if (isLamp(currRow, currColumn)) {
          return true;
        }
        currRow += rowDirection[direction];
        currColumn += colDirection[direction];
      }
    }

    return false;
  }

  /** Getter method for the current active Puzzle instance */
  @Override
  public Puzzle getActivePuzzle() {
    return puzzleLibrary.getPuzzle(puzzleIndex);
  }

  /** Getter method for the active puzzle index */
  @Override
  public int getActivePuzzleIndex() {
    return puzzleIndex;
  }

  /**
   * Setter method for the current active Puzzle index. If the passed index is out of bounds, this
   * method should throw an IndexOutOfBoundsException
   *
   * @param index
   */
  @Override
  public void setActivePuzzleIndex(int index) {
    if (index >= puzzleLibrary.size() || index < 0) {
      throw new IndexOutOfBoundsException("SetActivePuzzleIndex Error");
    }
    puzzleIndex = index;
    currentPuzzle = puzzleLibrary.getPuzzle(puzzleIndex);
    int rows = currentPuzzle.getHeight();
    int cols = currentPuzzle.getWidth();
    lamps = new int[rows][cols];

    Notify();
  }

  /** Getter method for the number of puzzles contained in the internal PuzzleLibrary */
  @Override
  public int getPuzzleLibrarySize() {
    return puzzleLibrary.size();
  }

  /** Resets the active puzzle by removing all lamps which have been placed */
  @Override
  public void resetPuzzle() {
    for (int r = 0; r < currentPuzzle.getHeight(); r++) {
      for (int c = 0; c < currentPuzzle.getWidth(); c++) {
        lamps[r][c] = 0;
      }
    }
    Notify();
  }

  /**
   * Returns true if the active puzzle is solved (i.e. every clue is satisfied and every corridor is
   * illuminated)
   */
  @Override
  public boolean isSolved() {
    for (int r = 0; r < currentPuzzle.getHeight(); r++) {
      for (int c = 0; c < currentPuzzle.getWidth(); c++) {

        if (currentPuzzle.getCellType(r, c) == CellType.CORRIDOR) {
          if (!isLit(r, c)) {
            return false;
          } else {
            if (isLamp(r, c)) {
              if (isLampIllegal(r, c)) {
                return false;
              }
            }
          }

        } else {
          if (currentPuzzle.getCellType(r, c) == CellType.CLUE) {
            if (!isClueSatisfied(r, c)) {
              return false;
            }
          }
        }
      }
    }
    return true;
  }

  /**
   * Returns true if the clue located at row r, column c of the active puzzle is satisfied (i.e. has
   * exactly the number of lamps adjacent as is specified by the clue). Throws an
   * IndexOutOfBoundsException if r or c is out of bounds, or an IllegalArgumentException if the
   * cell is not type CLUE
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isClueSatisfied(int r, int c) {
    if (!isValidPosition(r, c, currentPuzzle)) {
      throw new IndexOutOfBoundsException("Index is out of bounds for isClueSatisfied");
    } else if (currentPuzzle.getCellType(r, c) != CellType.CLUE) {
      throw new IllegalArgumentException("Cell is not a Clue within isClueSatisfied");
    }
    int clue = currentPuzzle.getClue(r, c);
    int[] rowDirection = {-1, 1, 0, 0};
    int[] colDirection = {0, 0, -1, 1};

    for (int direction = 0; direction < 4; direction++) {

      int currRow = r + rowDirection[direction];
      int currColumn = c + colDirection[direction];

      if (isValidPosition(currRow, currColumn, currentPuzzle)
          && currentPuzzle.getCellType(currRow, currColumn) == CellType.CORRIDOR
          && isLamp(currRow, currColumn)) {
        clue -= 1;
      }
    }

    return clue == 0;
  }

  /**
   * Adds an observer to the model
   *
   * @param observer
   */
  @Override
  public void addObserver(ModelObserver observer) {
    observers.add(observer);
  }

  /**
   * Removes an observer from the model
   *
   * @param observer
   */
  @Override
  public void removeObserver(ModelObserver observer) {
    observers.remove(observer);
  }

  private boolean isValidPosition(int row, int column, Puzzle puzzle) {
    return row >= 0 && row < puzzle.getHeight() && column >= 0 && column < puzzle.getWidth();
  }

  private void Notify() {
    for (ModelObserver observer : observers) {
      observer.update(this);
    }
  }
}
