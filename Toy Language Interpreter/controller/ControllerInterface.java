package controller;

import exceptions.MyException;
import utils.PrgState;
import utils.list.ListInterface;

import java.util.List;

public interface ControllerInterface {
      void allSteps() throws  MyException;
      List<PrgState> removeCompletedPrg(List<PrgState> inPrgList);
      void oneStepForAll(List<PrgState> prgs) throws  MyException;
}
