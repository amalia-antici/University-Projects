package repository;

import exceptions.MyException;
import utils.PrgState;
import utils.list.ListInterface;

import java.util.List;


public interface RepositoryInterface {
    void addPrg(PrgState prg);
    void logPrgStateExec(PrgState prg) throws MyException;
    List<PrgState> getPrgList();
    void setPrgList(List<PrgState> prg);

}
