package model.statement;

import exceptions.MyException;
import model.type.Type;
import utils.PrgState;
import utils.dictionary.MyDict;

public interface Stmt {
    PrgState execute(PrgState prg) throws MyException;
    Stmt deepCopy();
    String toString();
    MyDict<String, Type> typecheck(MyDict<String, Type> typeEnv) throws MyException;
}
