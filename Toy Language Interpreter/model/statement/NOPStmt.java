package model.statement;

import exceptions.MyException;
import model.type.Type;
import utils.PrgState;
import utils.dictionary.MyDict;

public class NOPStmt implements Stmt{
    public PrgState execute(PrgState prg) throws MyException
    {
        return prg;
    }
    public Stmt deepCopy()
    {
        return new NOPStmt();
    }
    public String toString()
    {
        return "No operation.";
    }

    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        return typeEnv;
    }

}
