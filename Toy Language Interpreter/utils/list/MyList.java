package utils.list;

import model.values.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MyList<T> implements ListInterface<T>{

    private List<T> list;
    public MyList()
    {
        list=new ArrayList<>();
    }
    @Override
    public void addItem(T item)
    {
        list.add(item);
    }
    @Override
    public T getItemFromPos(int index)
    {
        return list.get(index);
    }
    @Override
    public String toString() {
        return list.toString();
    }
    @Override
    public ArrayList<T> getAll()
    {
        return new ArrayList<>(list);
    }
    @Override
    public void removeItem(T item)
    {
        list.remove(item);
    }

    @Override
    public ArrayList<T> deepCopy()
    {
        ArrayList<T> newList=new ArrayList<>();
        for ( var entry: this.list)
        {
            T val=entry;
            Value valCopied=((Value) val).deepCopy();
            newList.add((T) valCopied);
        }
        return newList;
    }

}
