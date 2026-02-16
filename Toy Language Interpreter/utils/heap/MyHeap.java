package utils.heap;
import exceptions.HeapException;
import model.values.Value;

import java.util.HashMap;
import java.util.Map;
import java.util.HashMap;

public class MyHeap<A,C> implements Heap<A,C>{
    private Map<A,C> heap;
    private int firstFreeAddr;

    public MyHeap()
    {
        this.heap= new HashMap<>();
        this.firstFreeAddr=1;
    }

    public void removeByKey(A addr)
    {
        if (!heap.containsKey(addr))
            throw new HeapException("Address not in heap!");
        heap.remove(addr);
    }
    public boolean isEmpty()
    {
        return heap.isEmpty();
    }
    public int size()
    {
        return heap.size();
    }
    public boolean isDefined(A addr)
    {
        return heap.containsKey(addr);
    }
    @Override
    public C getValueFromKey(A addr)
    {
        if (!heap.containsKey(addr))
        {
            throw new HeapException("Address not in heap!");
        }
        return heap.get(addr);
    }

    @Override
    public String toString()
    {
        if(heap.isEmpty())
            return "--\n";
        StringBuilder sb=new StringBuilder();
        for (A addr: heap.keySet())
        {
            sb.append(addr.toString()).append("-->").append(this.heap.get(addr).toString()).append("\n");
        }
        return sb.toString();
    }
    @Override
    public void update(A addr, C content)
    {
        if (!heap.containsKey(addr))
        {
            throw new HeapException("Address non existing can not be updated!");
        }
        heap.put(addr,content);
    }
    @Override
    public Map<A,C> getHeap()
    {
        return this.heap;
    }
    @Override
    public int allocate(C content)
    {
        heap.put((A) Integer.valueOf(firstFreeAddr), content);
        return firstFreeAddr++;
    }
    @Override
    public void setNewHeap(Map<A,C> newHeap)
    {
        this.heap=newHeap;
    }

    @Override
    public Heap<A,C> deepCopy()
    {
        MyHeap<A,C> newHeap=new MyHeap<>();
        newHeap.firstFreeAddr=this.firstFreeAddr;
        for(Map.Entry<A,C> entry: this.heap.entrySet())
        {
            A addr=entry.getKey();
            C content=entry.getValue();
            C deepCopyValue=(C) ((Value)content).deepCopy();

            newHeap.heap.put(addr,deepCopyValue);
        }
        return newHeap;
    }
}
