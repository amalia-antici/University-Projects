package model.expression;
import exceptions.MyException;
import model.type.Type;
import model.values.*;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import exceptions.ExpressionException;
import utils.heap.Heap;

public interface Exp {
    Value eval(InterfaceDict<String,Value> tbl, Heap<Integer,Value> heap) throws MyException;
    Exp deepCopy();
    String toString();
    Type typecheck(MyDict<String, Type> typeEnv) throws MyException;
}
