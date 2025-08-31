package com.comp301.a09akari.view;

import com.comp301.a09akari.SamplePuzzles;
import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.*;
import java.awt.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLauncher extends Application {
  public static void main(String[] args) {
    launch();
  }

  @Override
  public void start(Stage stage) {
    PuzzleLibraryImpl puzzlelibrary = new PuzzleLibraryImpl();
    puzzlelibrary.addPuzzle(new PuzzleImpl(SamplePuzzles.PUZZLE_01));
    puzzlelibrary.addPuzzle(new PuzzleImpl(SamplePuzzles.PUZZLE_02));
    puzzlelibrary.addPuzzle(new PuzzleImpl(SamplePuzzles.PUZZLE_03));
    puzzlelibrary.addPuzzle(new PuzzleImpl(SamplePuzzles.PUZZLE_04));
    puzzlelibrary.addPuzzle(new PuzzleImpl(SamplePuzzles.PUZZLE_05));

    ModelImpl model = new ModelImpl(puzzlelibrary);
    ControllerImpl controller = new ControllerImpl(model);

    FXComponent compiledView = new CompiledView(controller);

    stage.setTitle("Akari");
    stage.setResizable(true);

    Scene scene = new Scene(compiledView.render(), 650, 800);
    stage.setScene(scene);

    stage.setMinWidth(650);
    stage.setMinHeight(800);

    model.addObserver(
        (Model m) -> {
          scene.setRoot(compiledView.render());
        });

    stage.centerOnScreen();
    stage.show();
  }
}
