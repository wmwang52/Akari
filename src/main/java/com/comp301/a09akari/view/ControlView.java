package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class ControlView implements FXComponent {

  private ControllerImpl controller;

  public ControlView(ControllerImpl controller) {
    this.controller = controller;
  }

  /** Render the component and return the resulting Parent object */
  @Override
  public Parent render() {
    HBox controlButtonsBox = new HBox(10);
    controlButtonsBox.setAlignment(Pos.CENTER);
    controlButtonsBox.setPadding(new Insets(15, 12, 15, 12));

    BackgroundFill buttonBackgroundFill =
        new BackgroundFill(Color.web("#ececec"), CornerRadii.EMPTY, Insets.EMPTY);
    BorderStroke buttonBorderStroke =
        new BorderStroke(
            Color.web("#cfcfcf"), BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2));

    Button resetButton = new Button("Reset Puzzle");
    resetButton.setBackground(new Background(buttonBackgroundFill));
    resetButton.setBorder(new Border(buttonBorderStroke));
    resetButton.setFont(new Font("System", 14));
    resetButton.setOnAction(event -> controller.clickResetPuzzle());

    Button nextPuzzleButton = new Button("Next Puzzle");
    nextPuzzleButton.setBackground(new Background(buttonBackgroundFill));
    nextPuzzleButton.setBorder(new Border(buttonBorderStroke));
    nextPuzzleButton.setFont(new Font("System", 14));
    nextPuzzleButton.setOnAction(event -> controller.clickNextPuzzle());

    Text puzzleIndex =
        new Text(String.format("%s", "Puzzle #" + (controller.getPuzzleIndex() + 1)));
    puzzleIndex.setFont(new Font("System", 16));
    puzzleIndex.setFill(Color.web("#333"));

    Button previousPuzzleButton = new Button("Previous Puzzle");
    previousPuzzleButton.setBackground(new Background(buttonBackgroundFill));
    previousPuzzleButton.setBorder(new Border(buttonBorderStroke));
    previousPuzzleButton.setFont(new Font("System", 14));
    previousPuzzleButton.setOnAction(event -> controller.clickPrevPuzzle());

    Button randomPuzzleButton = new Button("Random Puzzle");
    randomPuzzleButton.setBackground(new Background(buttonBackgroundFill));
    randomPuzzleButton.setBorder(new Border(buttonBorderStroke));
    randomPuzzleButton.setFont(new Font("System", 14));
    randomPuzzleButton.setOnAction(event -> controller.clickRandPuzzle());

    controlButtonsBox
        .getChildren()
        .addAll(
            resetButton, nextPuzzleButton, puzzleIndex, previousPuzzleButton, randomPuzzleButton);

    return controlButtonsBox;
  }
}
