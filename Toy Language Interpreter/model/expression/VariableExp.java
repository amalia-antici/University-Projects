package model.expression;

import exceptions.DictionaryException;
import exceptions.ExpressionException;
import exceptions.MyException;
import model.type.Type;
import model.values.Value;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;

public class VariableExp implements Exp{
    private final String id;


    public VariableExp(String id)
    {
        this.id=id;
    }
    public Value eval(InterfaceDict<String,Value> tbl,  Heap<Integer,Value> heap) throws MyException
    {
        if (tbl.isDefined(id))
            return tbl.getValueFromKey(id);
        else
            throw new DictionaryException("Variable "+id +" is not defined!");
    }
    public Exp deepCopy()
    {
        return new VariableExp(id);
    }
    public String toString()
    {
        return id;
    }


    @Override
    public Type typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        if (!typeEnv.isDefined(id))
            throw new MyException("Variable "+id+" is not defined!");
        return typeEnv.getValueFromKey(id);
    }

}
