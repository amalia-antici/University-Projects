package utils;
import exceptions.MyException;
import exceptions.StackException;
import utils.dictionary.InterfaceDict;
import utils.heap.Heap;
import utils.list.ListInterface;
import utils.stack.InterfaceMyStack;
import model.statement.*;
import model.values.*;
import java.util.concurrent.atomic.AtomicInteger;

import java.io.BufferedReader;
import utils.heap.MyHeap;


public class PrgState {

    private static final AtomicInteger lastIdUsed=new AtomicInteger(0);

    private InterfaceMyStack<Stmt> exeStack;
    private InterfaceDict<String, Value> symTable;
    private ListInterface<Value> Out;
    private InterfaceDict<StringValue, BufferedReader> fileTable;
    private Heap<Integer, Value> heap;
    private IntValue id;

    public PrgState(InterfaceMyStack<Stmt> stack, InterfaceDict<String,Value> dict, ListInterface<Value> out, Stmt orgPrg,
                    InterfaceDict<StringValue, BufferedReader> fileTable, Heap<Integer, Value> heap)
    {
        this.exeStack=stack;
        this.symTable=dict;
        this.Out=out;
        this.fileTable=fileTable;
        this.heap=heap;
        exeStack.push(orgPrg);
        this.id= new IntValue(getNewId());
    }

    public IntValue getCrrId()
    {
        return this.id;
    }

    public static int getNewId()
    {
        return lastIdUsed.incrementAndGet();
    }

    public InterfaceMyStack<Stmt> getExeStack()
    {
        return exeStack;
    }
    public InterfaceDict<String,Value> getSymTable()
    {
        return symTable;
    }
    public ListInterface<Value> getOut()
    {
        return Out;
    }
    public InterfaceDict<StringValue, BufferedReader> getFileTable() { return fileTable;}
    public Heap<Integer, Value> getHeap() { return heap;}


    public void setExeStack(InterfaceMyStack<Stmt> stk)
    {
        this.exeStack=stk;
    }
    public void setSymTable(InterfaceDict<String, Value> dict)
    {
        this.symTable=dict;
    }
    public void setOut(ListInterface<Value> lst)
    {
        this.Out=lst;
    }
    public void setFileTable(InterfaceDict<StringValue, BufferedReader> ft){ this.fileTable=ft;}
    public void setHeap(Heap<Integer, Value> hp){ this.heap=hp;}

    public String toStringBasic()
    {
        return "\n" +id.toString()+". Program State is: \n"+
                "Execution Stack: "+exeStack+
                "\nSymbol Table: "+symTable+
                "\nOutput: "+Out+"\n"+
                "\nHeap: "+heap+"\n";
    }

    public String toString()
    {
        StringBuilder sb=new StringBuilder();
        sb.append("Program State ID: ");
        sb.append(id.toString());


        sb.append("\nExeStack_");
        sb.append(id.toString());
        sb.append("\n");
        var copyStack=exeStack.getAll();
        for(int i=copyStack.size()-1;i>=0;i--)
            sb.append(copyStack.get(i).toString()).append("\n");

        sb.append("\nSymTable_");
        sb.append(id.toString());
        sb.append("\n");
        var dictCopy=symTable.getAll();
        for (var entry : dictCopy.entrySet())
            sb.append(entry.getKey()).append("->").append(entry.getValue()).append("\n");

        sb.append("\nOut: \n");
        var outCopy=Out.getAll();
        for(int i=0;i<outCopy.size();i++)
            sb.append(outCopy.get(i).toString()).append("\n");

        sb.append("\nFileTable:\n");
        var fileCopy = fileTable.getAll();
        for (var entry : fileCopy.entrySet())
            sb.append(entry.getKey()).append("\n");

        sb.append("\nHeap:\n");
        var heapCopy = heap.getHeap();
        for (var entry : heapCopy.entrySet()) {
            sb.append(entry.getKey()).append("->").append(entry.getValue().toString()).append("\n");
        }

        sb.append("--------------------------------------------------------------------------------------------------------------------------------------------");

        return sb.toString();
    }

    public Boolean isNotCompleted()
    {
        if (!exeStack.isEmpty())
            return true;
        return false;
    }

    public PrgState oneStep() throws MyException
    {
        if (exeStack.isEmpty())
            throw new StackException("Execution stack is empty");
        Stmt crrStmt;
        crrStmt=exeStack.pop();
        return crrStmt.execute(this);
    }
}
