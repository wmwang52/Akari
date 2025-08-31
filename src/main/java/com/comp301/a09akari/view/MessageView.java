package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class MessageView implements FXComponent {

  private ControllerImpl controller;

  public MessageView(ControllerImpl controller) {
    this.controller = controller;
  }

  /** Render the component and return the resulting Parent object */
  @Override
  public Parent render() {
    StackPane stackPane = new StackPane();
    Text text;

    if (controller.isSolved()) {
      text = new Text("SOLVED");
      text.setFill(Color.GREEN);

    } else {
      text = new Text("NOT SOLVED");
      text.setFill(Color.RED);
    }

    text.setFont(Font.font("Verdana", FontWeight.BOLD, 20));

    stackPane.getChildren().add(text);

    stackPane.setAlignment(Pos.CENTER);

    stackPane.setPadding(new Insets(10));

    return stackPane;
  }
}
