package model.values;

import model.type.StringType;
import model.type.Type;

public class StringValue implements Value{
    String val;
    public StringValue(String val)
    {
        this.val=val;
    }

    @Override
    public Type getType()
    {
        return new StringType();
    }
    @Override
    public boolean equals(Value another)
    {
        return another instanceof StringValue && ((StringValue) another).val.equals(this.val);
    }
    @Override
    public Value deepCopy()
    {
        return new StringValue(val);
    }
    public String getVal()
    {
        return this.val;
    }
    @Override
    public String toString()
    {
        return this.val;
    }
}
