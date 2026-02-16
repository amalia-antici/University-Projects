package garbageCollector;

import model.values.RefValue;
import model.values.Value;
import utils.dictionary.MyDict;

import java.util.*;
import java.util.stream.Collectors;

public class SafeGarbageCollector implements GarbageCollector{
    @Override
    public List<Integer> getAddrFromSymTable(Collection<Value> symTableValues)
    {
        return symTableValues.stream()
                .filter(v->v instanceof RefValue)
                .map(v->{RefValue v1=(RefValue)v; return v1.getHeapAddr();})
                .collect(Collectors.toList());
    }
    @Override
    public Map<Integer,Value> collectGarbage(List<Integer> symTableAddr, Map<Integer,Value> heap)
    {
        List<Integer> getTo=getAllInnerAddr(symTableAddr,heap);
        return heap.entrySet()
                .stream().filter(e->getTo.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private List<Integer> getAllInnerAddr(List<Integer> symTableAddr, Map<Integer,Value> heap)
    {
        List<Integer> reachable=new ArrayList<>(symTableAddr);
        boolean added;
        do {
            added=false;
            for (int addr:new ArrayList<>(reachable)) {

                Value val=heap.get(addr);
                if (val instanceof RefValue) {
                    int inner=((RefValue) val).getHeapAddr();

                    if (!reachable.contains(inner)) {
                        reachable.add(inner);
                        added=true;
                    }
                }
            }
        } while (added);

        return reachable;

    }
}
