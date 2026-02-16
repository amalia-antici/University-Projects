package interpreter.commands;

import controller.Controller;
import exceptions.MyException;
import model.statement.Stmt;
import utils.dictionary.MyDict;

public class RunExample extends Command{
    private Controller ctrl;
    private Stmt example;

    public RunExample(String key, String desc, Controller ctrl, Stmt stmt)
    {
        super(key, desc);
        this.ctrl=ctrl;
        this.example=stmt;
    }
    @Override
    public void execute()
    {
        try {
            example.typecheck(new MyDict<>());
            ctrl.allSteps();
        }
        catch(MyException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
