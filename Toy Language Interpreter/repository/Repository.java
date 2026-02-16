package repository;

import exceptions.MyException;
import utils.PrgState;
import utils.list.ListInterface;
import utils.list.MyList;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Repository implements RepositoryInterface{
    private List<PrgState> prgStateList;
    private String logFilePath;

    public Repository(PrgState prg, String logFilePath)
    {
        this.prgStateList=new ArrayList<>();
        this.prgStateList.add(prg);
        this.logFilePath=logFilePath;
    }
    @Override
    public void addPrg(PrgState prg)
    {
        prgStateList.add(prg);
    }

    public void readLogFile()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Give the name of the file: ");
        this.logFilePath=sc.nextLine();
    }

    @Override
    public List<PrgState> getPrgList()
    {
        return prgStateList;
    }

    @Override
    public void setPrgList(List<PrgState> prg)
    {
        this.prgStateList=prg;
    }

    @Override
    public void logPrgStateExec(PrgState prg) throws MyException {
        if (logFilePath == null)
            readLogFile();

        PrintWriter logFile;
        try {
            logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));

        } catch (IOException e) {
            throw new MyException(e.getMessage());
        };
        logFile.println(prg.toString());
        logFile.close();

    }

}