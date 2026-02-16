package utils.heap;
import java.util.Map;

public interface Heap<A,C> {
    String toString();
    void removeByKey(A addr);
    boolean isEmpty();
    int size();
    public boolean isDefined(A addr);
    C getValueFromKey(A addr);
    void update(A addr, C content);
    Map<A,C> getHeap();
    int allocate(C content);
    public void setNewHeap(Map<A,C> newHeap);
    Heap<A,C> deepCopy();

}
