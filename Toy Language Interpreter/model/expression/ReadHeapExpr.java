package model.expression;

import exceptions.MyException;
import model.type.RefType;
import model.type.Type;
import model.values.RefValue;
import model.values.Value;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;

public class ReadHeapExpr implements Exp{
    private Exp expr;

    public ReadHeapExpr(Exp expr)
    {
        this.expr=expr;
    }
    @Override
    public Value eval(InterfaceDict<String,Value> tbl,  Heap<Integer,Value> heap) throws MyException
    {
        Value val=expr.eval(tbl, heap);
        if(!(val instanceof RefValue refVal))
        {
            throw new MyException("Expression not of RefType!");
        }
        int addr=refVal.getHeapAddr();
        if (!heap.isDefined(addr))
        {
            throw new MyException("Address not found in heap!");
        }
        return heap.getValueFromKey(addr);
    }
    @Override
    public Exp deepCopy()
    {
        return new ReadHeapExpr(expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "readHeap( "+expr.toString()+" )";
    }

    @Override
    public Type typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typ=expr.typecheck(typeEnv);
        if (typ instanceof RefType)
        {
            RefType reft=(RefType) typ;
            return reft.getInner();
        }
        else
            throw new MyException("Read Heap argument not of type Ref!");
    }
}
