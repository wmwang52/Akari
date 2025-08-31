package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.CellType;
import java.util.Objects;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class PuzzleView implements FXComponent {
  private ControllerImpl controller;

  public PuzzleView(ControllerImpl controller) {
    this.controller = controller;
  }

  @Override
  public Parent render() {
    int windowWidth = 800;
    int windowHeight = 600;
    int maxCells =
        Math.max(controller.getActivePuzzle().getHeight(), controller.getActivePuzzle().getWidth());
    int cellSize = Math.min(windowWidth, windowHeight) / maxCells;

    GridPane akariGrid = new GridPane();
    akariGrid.setAlignment(Pos.TOP_CENTER);
    for (int r = 0; r < controller.getActivePuzzle().getHeight(); r++) {
      for (int c = 0; c < controller.getActivePuzzle().getWidth(); c++) {

        StackPane boxPane = new StackPane();
        Text numOfClues = new Text();
        BackgroundFill backgroundColor;

        BorderStroke borderColor =
            new BorderStroke(
                Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(2));
        Border border = new Border(borderColor);

        if (controller.getActivePuzzle().getCellType(r, c) == CellType.CLUE) {

          numOfClues = new Text(String.format("%d", controller.getActivePuzzle().getClue(r, c)));
          backgroundColor = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);

          if (controller.isClueSatisfied(r, c)) {
            numOfClues.setFill(Color.YELLOW);
          } else {
            numOfClues.setFill(Color.WHITE);
          }
          numOfClues.setFont(Font.font(50));

        } else if (controller.getActivePuzzle().getCellType(r, c) == CellType.WALL) {
          backgroundColor = new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY);

        } else {
          if (controller.isLamp(r, c)) {

            if (controller.isLampIllegal(r, c)) {
              numOfClues = new Text("❌");
              backgroundColor = new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY);
              numOfClues.setFont(Font.font(50));

            } else {
              Image lampImage =
                  new Image(
                      Objects.requireNonNull(getClass().getResourceAsStream("/light-bulb.png")));
              ImageView lampImageView = new ImageView(lampImage);
              lampImageView.setFitWidth(cellSize - 10);
              lampImageView.setFitHeight(cellSize - 10);

              lampImageView.setPreserveRatio(true);

              boxPane.getChildren().add(lampImageView);

              backgroundColor = new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY);
            }
          } else if (controller.isLit(r, c)) {
            backgroundColor = new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY);
          } else {
            backgroundColor = new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY);
          }

          int row = r;
          int col = c;
          boxPane.setOnMouseClicked(
              (MouseEvent event) -> {
                controller.clickCell(row, col);
              });
        }

        boxPane.getChildren().add(numOfClues);

        boxPane.setAlignment(Pos.CENTER);
        Background background = new Background(backgroundColor);
        boxPane.setBackground(background);

        boxPane.setBorder(border);

        boxPane.setPrefSize(cellSize, cellSize);

        akariGrid.add(boxPane, c, r);
      }
    }

    return akariGrid;
  }
}
