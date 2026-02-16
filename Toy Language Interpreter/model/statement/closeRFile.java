package model.statement;

import exceptions.DictionaryException;
import exceptions.MyException;
import model.type.StringType;
import model.type.Type;
import utils.PrgState;
import model.expression.*;
import model.values.*;
import utils.dictionary.MyDict;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;

public class closeRFile implements Stmt{
    Exp expr;

    public closeRFile(Exp expr)
    {
        this.expr=expr;
    }
    @Override
    public PrgState execute(PrgState prg) throws MyException {
        Value val;
        try {
            val = expr.eval(prg.getSymTable(), prg.getHeap());
            if (!val.getType().equals(new StringType()))
                throw new MyException("Expression is not a string!");

            StringValue stringValue = (StringValue) val;
            BufferedReader br;
            br = prg.getFileTable().getValueFromKey(stringValue);

            if (br==null)
                throw new MyException("File "+stringValue.getVal()+" is not opened!");

            br.close();
            prg.getFileTable().removeByKey(stringValue);

            return prg;
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        } catch (IOException e) {
            throw new MyException(e.getMessage());
        }
    }
    @Override
    public Stmt deepCopy()
    {
        return new closeRFile(expr.deepCopy());
    }
    @Override
    public String toString()
    {
        return "closeRFile ( "+expr+" )";
    }

    @Override
    public MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException
    {
        Type typexpr=expr.typecheck(typeEnv);
        if (!typexpr.equals(new StringType()))
            throw new MyException("Expression is not of type string in close file!");

        return typeEnv;
    }

}
