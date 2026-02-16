package model.expression;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.type.BoolType;
import model.type.IntType;
import model.type.Type;
import model.values.BoolValue;
import model.values.Value;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;

public class LogicExp implements Exp{

    public enum Operator {
        AND("&&"),
        OR("||");

        private final String symbol;
        Operator(String symbol)
        {
            this.symbol=symbol;
        }
        public String getSymbol()
        {
            return symbol;
        }

    }


    private Exp e1;
    private Exp e2;
    private Operator op;

    public LogicExp(Exp e1, Exp e2, Operator op)
    {
        this.e1=e1;
        this.e2=e2;
        this.op=op;
    }

    @Override
    public Value eval(InterfaceDict<String,Value> tbl, Heap<Integer,Value> heap) throws MyException
    {
        Value v1, v2;
        v1=e1.eval(tbl,heap);
        if (v1.getType().equals(new BoolType()))
        {
            v2=e2.eval(tbl,heap);
            if (v2.getType().equals(new BoolType()))
            {
                BoolValue b1=(BoolValue)v1;
                BoolValue b2=(BoolValue) v2;
                boolean n1, n2;
                n1=b1.getValue();
                n2=b2.getValue();
                return switch(op)
                {
                    case AND -> new BoolValue(n1&&n2);
                    case OR -> new BoolValue(n1||n2);
                    default -> throw new MyException("Invalid logical operator!");
                };

            }
            else
                throw new ExpressionException("Second operand is not boolean!");
        }
        else
            throw new ExpressionException("First operand is not boolean!");
    }

    @Override
    public Exp deepCopy()
    {
        return new LogicExp(e1.deepCopy(), e2.deepCopy(), op);
    };
    @Override
    public String toString()
    {

        return e1+op.symbol+e2;
    }

    @Override
    public Type typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typ1, typ2;
        typ1=e1.typecheck(typeEnv);
        typ2=e2.typecheck(typeEnv);
        if(typ1.equals(new BoolType()))
        {
            if (typ2.equals(new BoolType()))
            {
                return new BoolType();
            }
            else
            {
                throw new MyException("Second operand not a boolean!");
            }
        }
        else
        {
            throw new MyException("First operand not a boolean!");
        }
    }
}
