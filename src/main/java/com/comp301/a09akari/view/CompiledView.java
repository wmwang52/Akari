package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class CompiledView implements FXComponent {

  private ControllerImpl controller;

  public CompiledView(ControllerImpl controller) {
    this.controller = controller;
  }

  /** Render the component and return the resulting Parent object */
  @Override
  public Parent render() {
    BorderPane compiledView = new BorderPane();

    VBox topAndCenter = new VBox();
    topAndCenter.setSpacing(10);

    FXComponent messageView = new MessageView(controller);
    FXComponent puzzleView = new PuzzleView(controller);

    topAndCenter.getChildren().addAll(messageView.render(), puzzleView.render());

    compiledView.setCenter(topAndCenter);

    FXComponent controlView = new ControlView(controller);
    compiledView.setBottom(controlView.render());

    return compiledView;
  }
}
