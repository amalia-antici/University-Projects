package garbageCollector;

import model.values.RefValue;
import model.values.Value;

import java.sql.Ref;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Collection;

public class UnsafeGarbageCollector implements GarbageCollector{

    @Override
    public Map<Integer,Value> collectGarbage(List<Integer> symTableAddr, Map<Integer,Value> heap)
    {
        return heap.entrySet().stream()
                .filter(e->symTableAddr.contains(e.getKey()))
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
    @Override
    public List<Integer> getAddrFromSymTable (Collection<Value> symTableValues)
    {
        return symTableValues.stream()
                .filter(v->v instanceof RefValue)
                .map(v->{RefValue v1=(RefValue)v; return v1.getHeapAddr();})
                .collect(Collectors.toList());
    }
}
