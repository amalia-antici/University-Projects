package gui;

import controller.Controller;
import exceptions.MyException;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Pair;
import model.values.Value;
import utils.PrgState;

import java.util.ArrayList;
import java.util.List;

public class RunSceneGUI {
    private final Controller ctrl;
    private TableView<Pair<Integer, Value>> heapTable;
    private TableView<Pair<String, Value>> symTable;
    private ListView<String> outList;
    private ListView<String> fileTable;
    private ListView<Integer> prgStatesList;
    private ListView<String> exeStackList;
    private Label nrOfPrgStates;
    private Button runOneStepButton;
    private int lastPrgStateCount=-1;
    private PrgState selectedProgram;

    public RunSceneGUI(Controller ctrl)
    {
        this.ctrl=ctrl;
    }
    public Scene createRunScene(Stage primaryStage)
    {

        prgStatesList = createPrgStatesTable();
        prgStatesList.getSelectionModel().selectedItemProperty()
                    .addListener((obs,oldVal,newVal)->
                    {
                            if (newVal==null) { return;}
                    selectedProgram=ctrl.getRepo().getPrgList().stream().filter(p->p.getCrrId().getValue()==newVal)
                            .findFirst().orElse(null);
                            if (selectedProgram!=null)
                            {
                                populateExeStack(selectedProgram);
                                populateSymTable(selectedProgram);
                            }
        });

        VBox mainLayout=new VBox(10);
        Label title=new Label("Ready to run the program?");
        title.setStyle("-fx-font-size:18px;");

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: mistyrose");

        nrOfPrgStates=new Label("Number of program states for now: ");

        //--------UP PART: HEAP, OUT, FILES, PRGSTATES IDS--------------
        HBox upPart=new HBox(10);
        upPart.setAlignment(Pos.CENTER);

        //---1. heap
        VBox heapBox=new VBox(5);
        heapTable = createHeapTable();
        Label heapLabel=new Label("Heap Table");
        heapLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        heapBox.setAlignment(Pos.CENTER);
        heapBox.getChildren().addAll(heapLabel, heapTable);

        //---2. out
        VBox outBox=new VBox(5);
        outList = createOut();
        Label outLabel=new Label("Out Table");
        outLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        outBox.setAlignment(Pos.CENTER);
        outBox.getChildren().addAll(outLabel, outList);

        //---3. files
        VBox filesBox=new VBox(5);
        fileTable = createFileTable();
        Label fileLabel=new Label("Filenames Table");
        fileLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        filesBox.setAlignment(Pos.CENTER);
        filesBox.getChildren().addAll(fileLabel, fileTable);

        //---4. prg states
        VBox prgStatesBox=new VBox(5);
        Label prgLabel=new Label("Program States IDs");
        prgStatesBox.setAlignment(Pos.CENTER);
        prgLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        prgStatesBox.getChildren().addAll(prgLabel, prgStatesList);

        upPart.getChildren().addAll(heapBox,outBox, filesBox, prgStatesBox);

        //----LOW PART: SymbolTable, ExeStackTable, Run one step button
        HBox lowPart=new HBox(10);
        lowPart.setAlignment(Pos.CENTER);

        //---5. SymbolTable
        VBox symbolTableBox=new VBox(5);
        symTable = createSymTable();
        symbolTableBox.setAlignment(Pos.CENTER);
        Label symbolTableLabel=new Label("Symbol Table");
        symbolTableLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        symbolTableBox.getChildren().addAll(symbolTableLabel, symTable);

        //---6. ExeStack
        VBox stackTableBox=new VBox(5);
        exeStackList = createStackView();
        stackTableBox.setAlignment(Pos.CENTER);
        Label stackTableLabel=new Label("Execution Stack");
        stackTableLabel.setStyle("-fx-font-weight: bold; -fx-font-size:12px");
        stackTableBox.getChildren().addAll(stackTableLabel,exeStackList);

        //---7. Run one step
        runOneStepButton=new Button("Run one step");
        runOneStepButton.setStyle("-fx-background-color: lightblue");
        runOneStepButton.setOnAction(e->
        {
            try {
                ctrl.oneStepForAllGUI();
                //javafx.application.Platform.runLater(this::refreshData);
                refreshData();
            } catch (MyException ex) {
                Alert alert=new Alert(Alert.AlertType.ERROR);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });


        lowPart.getChildren().addAll(symbolTableBox, stackTableBox, runOneStepButton);


        mainLayout.getChildren().addAll(title, nrOfPrgStates, upPart, lowPart);
        refreshData();

        return new Scene(mainLayout, 1000,600);
    }

    private TableView<Pair<Integer,Value>> createHeapTable()
    {
            TableView<Pair<Integer, Value>> table=new TableView<>();

            TableColumn<Pair<Integer,Value>, Integer> addrsColumn=new TableColumn<>("Address");
            addrsColumn.setCellValueFactory(data-> new SimpleIntegerProperty(data.getValue().getKey()).asObject());

            TableColumn<Pair<Integer, Value>, String> valueColumn=new TableColumn<>("Value");
            valueColumn.setCellValueFactory(data-> new SimpleStringProperty(data.getValue().getValue().toString()));

            table.getColumns().addAll(addrsColumn, valueColumn);

            table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
            table.setEditable(false);

            return table;
    }

    private ListView<String> createOut()
    {
        ListView<String> out=new ListView<>();

        return out;
    }

    private ListView<String> createFileTable()
    {
        ListView<String> fileTable=new ListView<>();

        return fileTable;
    }

    private ListView<Integer> createPrgStatesTable()
    {
        ListView<Integer> prgStates=new ListView<>();

        return prgStates;
    }

    private TableView<Pair<String, Value>> createSymTable()
    {
        TableView<Pair<String, Value>> table = new TableView<>();

        TableColumn<Pair<String, Value>, String> nameColumn=new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKey()));

        TableColumn<Pair<String, Value>, String> valueColumn=new TableColumn<>("Value");
        valueColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getValue().toString()));

        table.getColumns().addAll(nameColumn, valueColumn);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setEditable(false);

        return table;
    }
    private ListView<String> createStackView()
    {
        ListView<String> stack=new ListView<>();
        return stack;
    }

    public void refreshData()
    {
        var prgStates=ctrl.getRepo().getPrgList();
        nrOfPrgStates.setText("Number of program states: "+ prgStates.size());

        //boolean allStacksEmpty=prgStates.stream().allMatch(prg->prg.getExeStack().isEmpty());

//        if (prgStates.isEmpty())
//        {
//            runOneStepButton.setDisable(true);
//            runOneStepButton.setText("Program finished!");
//            return;
//        }

//        Integer selectedPrgId=prgStatesList.getSelectionModel().getSelectedItem();
//        PrgState crrPrgState;
//        if (selectedPrgId==null)
//            crrPrgState=prgStates.get(0);
//        else
//        {
//            crrPrgState=prgStates.stream().filter(p->p.getCrrId().getValue()==selectedPrgId)
//                    .findFirst().orElse(prgStates.get(0));
//        }
//        populateHeap(crrPrgState);
//        populateExeStack(crrPrgState);
//        populateOut(crrPrgState);
//        populateFileTable(crrPrgState);
//        if(prgStates.size()!=lastPrgStateCount) {
//            populatePrgStateIDs(prgStates);
//            lastPrgStateCount=prgStates.size();
//        }
//        populateSymTable(crrPrgState);

        populatePrgStateIDs(prgStates);
        if (selectedProgram==null && !prgStates.isEmpty())
        {
            selectedProgram=prgStates.get(0);
            prgStatesList.getSelectionModel().select(0);
        }
        if(!prgStates.isEmpty())
        {
            populateHeap(selectedProgram);
            populateOut(selectedProgram);
            populateOut(selectedProgram);
            populateFileTable(selectedProgram);
            populateSymTable(selectedProgram);
            populateExeStack(selectedProgram);
        }
    }


    //-----private methods to update the data

    private void populateHeap(PrgState prg)
    {
        heapTable.getItems().clear();
        prg.getHeap().getHeap().forEach((addr, val)-> heapTable.getItems().add(new Pair<>(addr, val)));
    }

    private void populateSymTable(PrgState prg)
    {
        symTable.getItems().clear();
        prg.getSymTable().getAll().forEach((k,v)-> symTable.getItems().add(new Pair<>(k,v)));
    }

    private void populateOut(PrgState prg)
    {
        outList.getItems().clear();
        prg.getOut().getAll().forEach(v-> outList.getItems().add(v.toString()));
    }

    private void populateFileTable(PrgState prg)
    {
        fileTable.getItems().clear();
        prg.getFileTable().getAll().keySet().forEach(file-> fileTable.getItems().add(file.toString()));
    }

    private void populateExeStack(PrgState prg)
    {
        exeStackList.getItems().clear();
        var stack=prg.getExeStack().getAll();
        for(int i=stack.size()-1;i>=0;i--)
            exeStackList.getItems().add(stack.get(i).toString());
            //exeStackList.getItems().add(stack.get(i).getClass().getSimpleName());
    }

    private void populatePrgStateIDs(List<PrgState> prgStates)
    {
        List<Integer> tempList=new ArrayList<>();
        prgStates.forEach(p->tempList.add(p.getCrrId().getValue()));
        prgStatesList.getItems().setAll(tempList);
    }


}
