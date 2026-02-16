package model.type;

import model.values.StringValue;
import model.values.Value;

public class StringType implements Type{

    private String type="String";
    @Override
    public boolean equals(Object another)
    {
        return another instanceof StringType;
    }
    @Override
    public String toString()
    {
        return type;
    }
    @Override
    public Type deepCopy()
    {
        return new StringType();
    }
    @Override
    public Value defaultValue()
    {
       return new StringValue("-");
    }
}
