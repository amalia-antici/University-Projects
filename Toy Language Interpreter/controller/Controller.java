package controller;

import exceptions.MyException;
import garbageCollector.GarbageCollector;
import garbageCollector.SafeGarbageCollector;
import gui.RunSceneGUI;
import model.values.IntValue;
import model.values.Value;
import utils.PrgState;
import repository.RepositoryInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Controller implements ControllerInterface {
    private RepositoryInterface repo;
    private ExecutorService executor;

    public Controller(RepositoryInterface repo) {
        this.repo = repo;
    }

    @Override
    public void allSteps() throws MyException {
        this.executor = Executors.newFixedThreadPool(2);

        GarbageCollector gc = new SafeGarbageCollector();

        List<PrgState> prgList = removeCompletedPrg(repo.getPrgList());

        while (prgList.size() > 0) {
            List<Value> allSymVals = prgList.stream().flatMap(p -> p.getSymTable().getAll().values().stream()).collect(Collectors.toList());

            List<Integer> addrs = gc.getAddrFromSymTable(allSymVals);

            Map<Integer, Value> newHeap = gc.collectGarbage(addrs, prgList.get(0).getHeap().getHeap());
            prgList.forEach(p -> p.getHeap().setNewHeap(newHeap));

            oneStepForAll(prgList);
            prgList = removeCompletedPrg(repo.getPrgList());
        }
        executor.shutdown();
        //
        repo.setPrgList(prgList);
    }

    @Override
    public List<PrgState> removeCompletedPrg(List<PrgState> inPrgList) {
        return inPrgList.stream().filter(PrgState::isNotCompleted).collect(Collectors.toList());
    }

    @Override
    public void oneStepForAll(List<PrgState> prgs) throws MyException {
        //initial logging
        prgs.forEach(p -> {
            try {
                repo.logPrgStateExec(p);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });

        //process prgs and any newly created prgs until no new ones appear
        List<PrgState> toExecute = prgs;
        List<PrgState> allPrgsThisRound = new ArrayList<>(prgs);

        while (!toExecute.isEmpty()) {
            List<Callable<PrgState>> callList = toExecute.stream()
                    .filter(PrgState::isNotCompleted)
                    .map((PrgState p) -> (Callable<PrgState>) p::oneStep)
                    .collect(Collectors.toList());

            List<PrgState> newPrgList;
            try {
                newPrgList = executor.invokeAll(callList).stream()
                        .map(f -> {
                            try {
                                return f.get();
                            } catch (ExecutionException e) {
                                return null;
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                                return null;
                            }
                        })
                        .filter(p -> p != null)
                        .collect(Collectors.toList());
            } catch (InterruptedException e) {
                throw new MyException(e.getMessage());
            }
            //add returned children to the set to execute next within this round but avoid re-executing prgs that have
            //already been executed in this round
            List<PrgState> newlyAdded = new ArrayList<>();
            for (PrgState np : newPrgList) {
                if (!allPrgsThisRound.contains(np)) {
                    allPrgsThisRound.add(np);
                    newlyAdded.add(np);
                }
            }
            toExecute = newlyAdded;
        }

        //log again after running everything
        allPrgsThisRound.forEach(p -> {
            try {
                repo.logPrgStateExec(p);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });
        repo.setPrgList(allPrgsThisRound);
    }

    public RepositoryInterface getRepo() {
        return repo;
    };

    public void oneStepForAllGUI() throws MyException
    {
       executor=Executors.newFixedThreadPool(2);

        List<PrgState> prgList=repo.getPrgList();
        if (prgList.isEmpty())
        {
            executor.shutdown();
            return;
        }
        oneStepForAll(prgList);

        executor.shutdown();


    }
}
