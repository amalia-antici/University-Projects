package model.expression;

import exceptions.MyException;
import model.type.BoolType;
import model.type.IntType;
import model.type.Type;
import model.values.BoolValue;
import model.values.IntValue;
import model.values.Value;
import utils.dictionary.InterfaceDict;
import utils.dictionary.MyDict;
import utils.heap.Heap;

public class RelExp implements Exp{

    public enum Operator {
        BIGGER(">"),
        BIGGER_EQUAL(">="),
        EQUAL("=="),
        NOT_EQUAL("!="),
        SMALLER("<"),
        SMALLER_EQUAL("<=");

        private final String symbol;

        Operator(String symbol) {
            this.symbol = symbol;
        }
        String getSymbol()
        { return symbol;}
    }

    private Exp exp1;
    private Exp exp2;
    private Operator op;

    public RelExp(Exp ex1, Exp ex2, Operator op)
    {
        this.exp1=ex1;
        this.exp2=ex2;
        this.op=op;
    }

    @Override
    public Value eval(InterfaceDict<String,Value> tbl,  Heap<Integer,Value> heap) throws MyException
    {
        Value v1, v2;
        v1=exp1.eval(tbl,heap);
        if (v1.getType().equals(new IntType()))
        {
            v2=exp2.eval(tbl,heap);
            if (v2.getType().equals(new IntType()))
            {
                IntValue i1=(IntValue)v1;
                IntValue i2=(IntValue) v2;
                int n1,n2;
                n1=i1.getValue();
                n2=i2.getValue();
                return switch (op)
                {
                    case BIGGER -> new BoolValue(n1>n2);
                    case BIGGER_EQUAL -> new BoolValue(n1>=n2);
                    case EQUAL -> new BoolValue(n1==n2);
                    case NOT_EQUAL -> new BoolValue(n1!=n2);
                    case SMALLER -> new BoolValue(n1<n2);
                    case SMALLER_EQUAL -> new BoolValue(n1<=n2);
                    default -> throw new MyException("Invalid relational operator!");
                };
            }
        }
        return new BoolValue(false);
    }
    @Override
    public Exp deepCopy()
    {
        return new RelExp(exp1.deepCopy(), exp2.deepCopy(), op);
    }
    @Override
    public String toString()
    {
        return exp1+op.getSymbol()+exp2;
    }

    @Override
    public Type typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typ1, typ2;
        typ1=exp1.typecheck(typeEnv);
        typ2=exp2.typecheck(typeEnv);
        if (typ1.equals(new IntType()))
        {
            if (typ2.equals(new IntType()))
            {
                return new BoolType();
            }
            else
                throw new MyException("Second operand not an integer!");
        }
        else
            throw new MyException("First operand not an integer!");
    }
}
