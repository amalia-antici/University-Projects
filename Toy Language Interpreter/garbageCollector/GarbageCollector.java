package garbageCollector;

import model.values.Value;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface GarbageCollector {
    List<Integer> getAddrFromSymTable(Collection<Value> symTableValues);
    Map<Integer,Value> collectGarbage(List<Integer> symTableAddr,Map<Integer,Value> heap);
}
