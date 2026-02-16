package model.expression;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.type.Type;
import model.values.Value;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;

public class ConstantValue implements Exp{
    private Value val;
    public ConstantValue(Value val)
    {
        this.val=val;
    }
    public Value eval(InterfaceDict<String,Value> tbl,  Heap<Integer,Value> heap) throws MyException, ExpressionException
    {
        return this.val;
    }
    public Exp deepCopy()
    {
        return new ConstantValue(val.deepCopy());
    }
    public String toString()
    {
        return val.toString();
    }
    public Type typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        return val.getType();
    }

}
