package interpreter;

import controller.Controller;
import model.statement.Stmt;
import model.values.StringValue;
import model.values.Value;
import repository.Repository;
import repository.RepositoryInterface;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;
import utils.heap.MyHeap;
import utils.list.ListInterface;
import utils.list.MyList;
import utils.stack.InterfaceMyStack;
import utils.stack.MyStack;
import interpreter.commands.ExitCommand;
import interpreter.commands.RunExample;

import java.io.BufferedReader;

public class Interpreter {

    private static PrgState createPrgState(Stmt orgPrg)
    {
        InterfaceMyStack<Stmt> exeStack=new MyStack<>();
        InterfaceDict<String, Value> symTable=new MyDict<>();
        ListInterface<Value> output=new MyList<>();
        InterfaceDict<StringValue, BufferedReader> fileTable=new MyDict<>();
        Heap<Integer, Value> heap=new MyHeap<>();

        return new PrgState(exeStack, symTable, output, orgPrg, fileTable, heap);
    }


    public static Controller createController(Stmt orgPrg, String logFile)
    {
        PrgState prgState=createPrgState(orgPrg);
        RepositoryInterface repo=new Repository(prgState, logFile);
        return new Controller(repo);
    }

    static void main(String[] args)
    {
        Stmt ex1= Examples.example1();
        Controller ctrl1=createController(ex1, "src\\files\\log1.txt");

        Stmt ex2=Examples.example2();
        Controller ctrl2=createController(ex2, "src\\files\\log2.txt");

        Stmt ex3=Examples.example3();
        Controller ctrl3=createController(ex3, "src\\files\\log3.txt");

        Stmt ex4=Examples.example4();
        Controller ctrl4=createController(ex4, "src\\files\\log4.txt");

        Stmt ex5=Examples.example5();
        Controller ctrl5=createController(ex5, "src\\files\\log5.txt");

        Stmt ex6=Examples.example1WithHeap();
        Controller ctrl6=createController(ex6, "src\\files\\log6.txt");

        Stmt ex7=Examples.example2WithHeap();
        Controller ctrl7=createController(ex7, "src\\files\\log7.txt");

        Stmt ex8=Examples.example3WithHeap();
        Controller ctrl8=createController(ex8, "src\\files\\log8.txt");

        Stmt ex9=Examples.example4WithHeap();
        Controller ctrl9=createController(ex9, "src\\files\\log9.txt");

        Stmt ex10=Examples.example1WithFork();
        Controller ctrl10=createController(ex10, "src\\files\\log10.txt");

        Stmt ex11=Examples.example2WithFork();
        Controller ctrl11=createController(ex11, "src\\files\\log11.txt");

        Stmt ex12=Examples.example1WithTypecheck();
        Controller ctrl12=createController(ex12, "src\\files\\log12.txt");

        Stmt ex13=Examples.example2WithTypecheck();
        Controller ctrl13=createController(ex13, "src\\files\\log13.txt");

        TextMenu menu= new TextMenu();
            menu.addCommand(new ExitCommand("0", "Exit"));
            menu.addCommand(new RunExample("1", ex1.toString(), ctrl1,ex1));
            menu.addCommand(new RunExample("2", ex2.toString(), ctrl2,ex2));
            menu.addCommand(new RunExample("3", ex3.toString(), ctrl3,ex3));
            menu.addCommand(new RunExample("4", ex4.toString(), ctrl4,ex4));
            menu.addCommand(new RunExample("5", ex5.toString(), ctrl5,ex5));
            menu.addCommand(new RunExample("6", ex6.toString(), ctrl6,ex6));
            menu.addCommand(new RunExample("7", ex7.toString(), ctrl7,ex7));
            menu.addCommand(new RunExample("8", ex8.toString(), ctrl8,ex8));
            menu.addCommand(new RunExample("9", ex9.toString(), ctrl9,ex9));
            menu.addCommand(new RunExample("10", ex10.toString(), ctrl10,ex10));
            menu.addCommand(new RunExample("11", ex11.toString(), ctrl11,ex11));
            menu.addCommand(new RunExample("12", ex12.toString(), ctrl12, ex12));
            menu.addCommand(new RunExample("13", ex13.toString(), ctrl13, ex13));

        menu.show();
    }
}
