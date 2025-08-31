package com.comp301.a09akari.controller;

import com.comp301.a09akari.model.Model;
import com.comp301.a09akari.model.Puzzle;

public class ControllerImpl implements AlternateMvcController {

  private Model model;

  public ControllerImpl(Model model) {
    this.model = model;
  }

  /** Handles the click action to go to the next puzzle */
  @Override
  public void clickNextPuzzle() {
    int currIndex = this.model.getActivePuzzleIndex() + 1;

    if (currIndex >= this.model.getPuzzleLibrarySize()) {
      this.model.setActivePuzzleIndex(0);

    } else {
      this.model.setActivePuzzleIndex(currIndex);
    }
  }

  /** Handles the click action to go to the previous puzzle */
  @Override
  public void clickPrevPuzzle() {
    int currIndex = this.model.getActivePuzzleIndex() - 1;

    if (currIndex >= 0) {
      this.model.setActivePuzzleIndex(currIndex);

    } else {
      this.model.setActivePuzzleIndex(this.model.getPuzzleLibrarySize() - 1);
    }
  }

  /** Handles the click action to go to a random puzzle */
  @Override
  public void clickRandPuzzle() {

    int ranIndex = (int) (Math.random() * this.model.getPuzzleLibrarySize());
    while (ranIndex == this.model.getActivePuzzleIndex()) {
      ranIndex = (int) (Math.random() * this.model.getPuzzleLibrarySize());
    }
    this.model.setActivePuzzleIndex(ranIndex);
  }

  /** Handles the click action to reset the currently active puzzle */
  @Override
  public void clickResetPuzzle() {
    model.resetPuzzle();
  }

  /**
   * Handles the click event on the cell at row r, column c
   *
   * @param r
   * @param c
   */
  @Override
  public void clickCell(int r, int c) {
    if (!isLamp(r, c)) {
      model.addLamp(r, c);
    } else {
      model.removeLamp(r, c);
    }
  }

  /**
   * Returns true if the CORRIDOR cell at row r, column c is lit
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isLit(int r, int c) {
    return model.isLit(r, c);
  }

  /**
   * Returns true if the CORRIDOR cell at row r, column c is a lamp
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isLamp(int r, int c) {
    return model.isLamp(r, c);
  }

  /**
   * Returns true if the CLUE cell at row r, column c is satisfied by nearby lamps
   *
   * @param r
   * @param c
   */
  @Override
  public boolean isClueSatisfied(int r, int c) {
    return model.isClueSatisfied(r, c);
  }

  /** Returns true if the active puzzle is solved */
  @Override
  public boolean isSolved() {
    return model.isSolved();
  }

  /** Getter method for the active puzzle */
  @Override
  public Puzzle getActivePuzzle() {
    return model.getActivePuzzle();
  }

  @Override
  public boolean isLampIllegal(int r, int c) {
    return model.isLampIllegal(r, c);
  }

  @Override
  public int getPuzzleIndex() {
    return model.getActivePuzzleIndex();
  }
}
