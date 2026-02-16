package utils.stack;

import exceptions.MyException;
import exceptions.StackException;
import model.statement.Stmt;

import java.util.ArrayList;


public class MyStack<T> implements InterfaceMyStack<T>{
    private ArrayList<T> stack;

    public MyStack()
    {
        stack=new ArrayList<>();
    }

    @Override
    public T pop() throws MyException {
        if (stack.isEmpty())
            throw new StackException("Stack is empty");

        return stack.remove(stack.size()-1);
    }
    @Override
    public void push(T val)
    {
        stack.add(val);
    }

    @Override
    public T top()
    {
        return stack.getLast();
    }

    @Override
    public boolean isEmpty()
    {
        return stack.isEmpty();
    }

    @Override
    public int size()
    {
        return stack.size();
    }

    @Override
    public ArrayList<T> getAll(){
        return new ArrayList<>(stack);
    }
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[Top -> ");

        for (int i = stack.size() - 1; i >= 0; i--)
        {
            sb.append(stack.get(i));
            if (i > 0)
                sb.append(" | ");
        }
        sb.append("]");
        return sb.toString();
    }
    @Override
    public ArrayList<T> deepCopy()
    {
        ArrayList<T> newStack=new ArrayList<>();
        for(var entry: this.stack)
        {
            Stmt stCopied=((Stmt) entry).deepCopy();
            newStack.add((T) stCopied);
        }
        return newStack;
    }
}
