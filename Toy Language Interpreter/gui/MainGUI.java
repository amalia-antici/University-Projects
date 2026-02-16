package gui;

import controller.Controller;
import exceptions.MyException;
import interpreter.Examples;
import interpreter.Interpreter;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.statement.Stmt;
import utils.dictionary.MyDict;

import java.util.List;

public class MainGUI extends Application {

    public void start(Stage primaryStage)
    {
        VBox base=new VBox(10);
        base.setAlignment(Pos.CENTER);
        base.setStyle("-fx-background-color:lightyellow");

        Label title=new Label("Welcome to the Toy Language Interpreter Application!");
        title.setStyle("-fx-font-size: 18px;");

        ListView<Stmt> programList=new ListView<>();
        programList.getItems().addAll(getAllExamples());
        programList.getSelectionModel().selectFirst();
        programList.setStyle("-fx-background-color: limegreen");


        Button selectButton=new Button("Select program");
        selectButton.setOnAction(e-> {
            Stmt selectedStmt=programList.getSelectionModel().getSelectedItem();
            int index=programList.getSelectionModel().getSelectedIndex();
            try {
                selectedStmt.typecheck(new MyDict<>());
                Controller ctrl= Interpreter.createController(selectedStmt,getFileName(index));

                RunSceneGUI runSceneGUI=new RunSceneGUI(ctrl);
                primaryStage.setScene(runSceneGUI.createRunScene(primaryStage));

            } catch (MyException ex) {
                Alert alert=new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Typecheck error");
                alert.setHeaderText("Typecheck failed!");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }

        });

        base.getChildren().addAll(title, programList, selectButton);

        Scene scene=new Scene(base, 1000,600);
        primaryStage.setTitle("Toy Language Interpreter");
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public static void main(String[] args)
    {
        launch(args);
    }


    private static List<Stmt> getAllExamples()
    {
        return List.of(
                Examples.example1(),
                Examples.example2(),
                Examples.example3(),
                Examples.example4(),
                Examples.example5(),
                Examples.example1WithHeap(),
                Examples.example2WithHeap(),
                Examples.example3WithHeap(),
                Examples.example4WithHeap(),
                Examples.example1WithFork(),
                Examples.example2WithFork(),
                Examples.example1WithTypecheck(),
                Examples.example2WithTypecheck(),
                Examples.exampleSwitch()
        );
    }
    private String getFileName(int index)
    {
        return "src\\files\\log"+(index+1)+".txt";
    }
}
