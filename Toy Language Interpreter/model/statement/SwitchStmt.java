package model.statement;

import exceptions.MyException;
import model.expression.RelExp;
import model.type.Type;
import utils.PrgState;
import utils.dictionary.MyDict;
import model.expression.Exp;

public class SwitchStmt implements Stmt{
    private Exp exp;
    private Exp exp1;
    private Exp exp2;
    private Stmt stmt1;
    private Stmt stmt2;
    private Stmt stmt3;

    public SwitchStmt(Exp exp, Exp exp1, Exp exp2, Stmt stmt1, Stmt stmt2, Stmt stmt3)
    {
        this.exp=exp;
        this.exp1=exp1;
        this.exp2=exp2;
        this.stmt1=stmt1;
        this.stmt2=stmt2;
        this.stmt3=stmt3;
    }
    public PrgState execute(PrgState prg) throws MyException
    {
        var exeStack=prg.getExeStack();
        var push=new IfStmt(new RelExp(exp, exp1, RelExp.Operator.EQUAL), stmt1,
                    new IfStmt(new RelExp(exp, exp2, RelExp.Operator.EQUAL), stmt2, stmt3)
                );
        exeStack.push(push);
        return null;
    }
    public Stmt deepCopy()
    {
        return new SwitchStmt(exp.deepCopy(), exp1.deepCopy(), exp2.deepCopy(), stmt1.deepCopy(), stmt2.deepCopy(), stmt3.deepCopy());
    }
    public String toString()
    {
        return "switch("+exp+") (case "+exp+":"+stmt1+") (case "+exp2+":"+stmt2+") (default: "+stmt3+")";
    }
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type type0=exp.typecheck(typeEnv);
        Type type1=exp1.typecheck(typeEnv);
        Type type2=exp2.typecheck(typeEnv);
        if (!(type0.equals(type1) && type1.equals(type2)))
            throw new MyException("Not matching types of expressions!");
        stmt1.typecheck(typeEnv);
        stmt2.typecheck(typeEnv);
        stmt3.typecheck(typeEnv);

        return typeEnv;
    }

}
