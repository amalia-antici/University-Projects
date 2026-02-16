package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.type.StringType;
import model.type.Type;
import utils.PrgState;
import model.expression.*;
import utils.dictionary.MyDict;
import utils.stack.InterfaceMyStack;
import model.values.*;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class openRFile implements Stmt{
    private Exp expr;

    public openRFile(Exp expr)
    {
        this.expr=expr;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException {

        try {
            Value val = expr.eval(prg.getSymTable(), prg.getHeap());
            if (!val.getType().equals(new StringType())) {
               throw new MyException("Expr is not a string!");
            }
            StringValue strVal = (StringValue) val;
            if (prg.getFileTable().isDefined(strVal)) {
                throw new DictionaryException("Value already defined!");
            }

            BufferedReader br = new BufferedReader(new FileReader(strVal.getVal()));
              prg.getFileTable().addToDictionary(strVal, br);
              return prg;
            }
            catch (FileNotFoundException e)
            {
                throw new MyException(e.getMessage());
            }
            catch(MyException e)
            {
                throw e;
            }
    }
    @Override
    public Stmt deepCopy()
    {
        return new openRFile(expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "openRFile ( "+ expr.toString()+" )";
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type expType=expr.typecheck(typeEnv);
        if (!expType.equals(new StringType()))
            throw new MyException("Open file: filename not of type string!");

        return typeEnv;
    }


}
