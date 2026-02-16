package utils.dictionary;

import exceptions.MyException;

import java.util.Map;

public interface InterfaceDict<Key,Val> {
    void addToDictionary(Key k, Val l);

    Val getValueFromKey(Key k) throws MyException;

    void updateDictionary(Key k, Val l);
    void removeByKey(Key k);
    void removeByKeyAndVal(Key k, Val l);
    boolean isDefined(Key k);
    String toString();
    Map<Key,Val> getAll();
    MyDict<Key,Val> deepCopy();
}

