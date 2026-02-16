package model.statement;

import exceptions.MyException;
import model.expression.Exp;
import model.type.RefType;
import model.values.RefValue;
import model.values.Value;
import utils.PrgState;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;
import utils.stack.InterfaceMyStack;
import model.type.*;

import java.sql.Ref;

public class NewStmt implements Stmt{

    private String var_name;
    private Exp expr;
    public NewStmt(String var_name, Exp expr)
    {
        this.var_name=var_name;
        this.expr=expr;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException
    {
        //InterfaceMyStack<Stmt> stack=prg.getExeStack();
        InterfaceDict<String, Value> symTable=prg.getSymTable();
        Heap<Integer,Value> heap=prg.getHeap();
        if (!symTable.isDefined(var_name))
            throw new MyException("Variable name not defined!");

        Value varValue=symTable.getValueFromKey(var_name);
        if (!(varValue.getType() instanceof RefType))
        {
            throw new MyException("Variable name not of type Ref!");
        }
        RefType refType=(RefType) varValue.getType();
        Type locationType=refType.getInner();
        Value val=expr.eval(symTable, prg.getHeap());
        if (!val.getType().equals(locationType))
        {
            throw new MyException("Expression not the same type as location!");
        }
        int newAddr=heap.allocate(val);

        symTable.updateDictionary(var_name, new RefValue(newAddr,locationType));

        return prg;
    }
    @Override
    public Stmt deepCopy()
    {
        return new NewStmt(var_name, expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "new( "+var_name+", "+expr.toString()+" )";
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typvar=typeEnv.getValueFromKey(var_name);
        if (!(typvar instanceof  RefType))
            throw new MyException("Variable in NEW STMT not of RefType");
        RefType ref=(RefType) typvar;
        Type typexpr=expr.typecheck(typeEnv);

        if (!typexpr.equals(ref.getInner()))
            throw new MyException("Expression type does not match reference location type");
        return  typeEnv;
    }

}
