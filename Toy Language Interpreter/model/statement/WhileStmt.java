package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.expression.Exp;
import model.type.BoolType;
import model.type.Type;
import model.values.BoolValue;
import model.values.Value;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.stack.InterfaceMyStack;

public class WhileStmt implements  Stmt{

    private Exp expr;
    private Stmt stmt;

    public WhileStmt(Exp expr, Stmt stmt)
    {
        this.expr=expr;
        this.stmt=stmt;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        InterfaceMyStack<Stmt> stack= prg.getExeStack();
        InterfaceDict<String, Value> symTable=prg.getSymTable();
        try {
            Value val = expr.eval(symTable, prg.getHeap());
            if (!val.getType().equals(new BoolType()))
            {
                throw new MyException("Expression is not of type bool!");
            }

                if (val.equals(new BoolValue(true))) {
                    stack.push(this);
                    stack.push(stmt);
                }
            }

        catch (MyException e)
        {
            throw new MyException(e.getMessage());
        }
        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new WhileStmt(expr.deepCopy(), stmt.deepCopy());
    }
    @Override
    public String toString()
    {
        return "while ("+expr.toString()+"): "+stmt.toString();
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type exprType=expr.typecheck(typeEnv);
        if (! exprType.equals(new BoolType()))
            throw new MyException("Expression in WHILE STMT not fo type boolean!");

        stmt.typecheck(typeEnv);
        return typeEnv;
    }
}
