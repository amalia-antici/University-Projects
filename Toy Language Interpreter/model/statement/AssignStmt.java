package model.statement;

import exceptions.MyException;
import exceptions.NotDeclared;
import exceptions.NotMatchException;
import utils.PrgState;
import model.expression.*;
import utils.dictionary.InterfaceDict;
import model.values.*;
import model.type.*;
import utils.dictionary.MyDict;

public class AssignStmt implements Stmt{
    private String id;
    private Exp expr;

    public AssignStmt(String id, Exp expr)
    {
        this.id=id;
        this.expr=expr;
    }

    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        InterfaceDict<String, Value> table=prg.getSymTable();
        if (table.isDefined(id))
        {
            Value val=expr.eval(table, prg.getHeap());
            Type type=table.getValueFromKey(id).getType();
            if (val.getType().equals(type))
            {
                table.updateDictionary(id, val);
            }
            else
            {
                throw new NotMatchException("Type of expression and assignment do not match!");
            }
        }
        else
            throw new NotDeclared("Variable was not declared!");

        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new AssignStmt(id, expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return id+"="+expr.toString();
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typevar=typeEnv.getValueFromKey(id);
        Type typeexpr=expr.typecheck(typeEnv);
        if (typevar.equals(typeexpr))
            return typeEnv;
        else
            throw new MyException("Assignment: right hand and left hand side have different types!");
    }
}
