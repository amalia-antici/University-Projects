package model.statement;

import exceptions.MyException;
import model.type.Type;
import utils.PrgState;
import utils.dictionary.MyDict;
import utils.stack.InterfaceMyStack;
import utils.stack.MyStack;

public class ForkStmt implements Stmt{
    private Stmt stmt;

    public ForkStmt(Stmt st)
    {
        this.stmt=st;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException
    {

        InterfaceMyStack<Stmt> newStack= new MyStack<>();
        var newSymTable=prg.getSymTable().deepCopy();
        var out=prg.getOut();
        var fileTable=prg.getFileTable();
        var heap=prg.getHeap();

        PrgState newPrg=new PrgState(newStack, newSymTable, out, stmt,fileTable,heap);

        return newPrg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new ForkStmt(stmt.deepCopy());
    }

    @Override
    public String toString()
    {
        return "fork( "+stmt.toString()+" )";
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        stmt.typecheck(typeEnv.deepCopy());
        return typeEnv;
    }
}
