package model.statement;

import exceptions.MyException;
import model.expression.Exp;
import model.type.RefType;
import model.type.Type;
import model.values.RefValue;
import model.values.Value;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;
import utils.heap.MyHeap;

public class WriteHeapStmt implements Stmt{
    private String var_name;
    private Exp expr;

    public WriteHeapStmt(String var_name, Exp expr)
    {
        this.expr=expr;
        this.var_name=var_name;
    }

    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        InterfaceDict<String, Value> symTable=prg.getSymTable();
        Heap<Integer,Value> heap=prg.getHeap();
        if(!symTable.isDefined(var_name))
        {
            throw new MyException("Variable name not defined!");
        }
        Value varVal=symTable.getValueFromKey(var_name);

        if (!(varVal instanceof RefValue))
        {
            throw new MyException("Variable name not RefValue!");
        }
        int addr=((RefValue) varVal).getHeapAddr();
        if (!heap.isDefined(addr))
        {
            throw new MyException("Address not in heap!");
        }
        Value exprVal=expr.eval(symTable,heap);
        if (!(exprVal.getType().equals(((RefValue) varVal).getLocationType())))
        {
            throw new MyException("Not a match between expression evaluation and location!");
        }
        heap.update(addr,exprVal);

        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new WriteHeapStmt(var_name, expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "writeHeap( "+var_name+", "+expr.toString()+" )";
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        if (!typeEnv.isDefined(var_name))
            throw new MyException("Variable name in WRITE HEAP STMT not declared!");

        Type varType=typeEnv.getValueFromKey(var_name);
        if (!(varType instanceof  RefType))
            throw new MyException("Variable name in WRITE HEAP STMT not of type RefType!");

        RefType refType=(RefType) varType;
        Type locationType=refType.getInner();

        Type exprType=expr.typecheck(typeEnv);
        if (!exprType.equals(locationType))
            throw new MyException("Expr type does not match ref inner type in WRITE HEAP STMT!");

        return typeEnv;
    }
}
