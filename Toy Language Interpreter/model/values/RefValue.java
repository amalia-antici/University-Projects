package model.values;

import model.type.RefType;
import model.type.Type;

public class RefValue implements Value{
    private int heapAddr;
    private Type locationType;

    public RefValue (int heapAddr, Type type)
    {
        this.heapAddr=heapAddr;
        this.locationType=type;
    }
    @Override
    public Type getType()
    {
        return new RefType(locationType);
    }
    @Override
    public boolean equals(Value another)
    {
        return another instanceof RefValue && heapAddr  ==((RefValue) another).heapAddr;
    }
    @Override
    public Value deepCopy()
    {
        return new RefValue(heapAddr, locationType.deepCopy());
    }
    @Override
    public String toString()
    {
        return "RefValue ("+heapAddr+","+locationType.toString()+" )";
    }

    public Type getLocationType(){ return locationType;}
    public int getHeapAddr(){ return heapAddr;}
}
