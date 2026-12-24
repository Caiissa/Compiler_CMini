package Value;

import type.Type;

public interface Value {

    static int asInt(Value v) {
        if (v instanceof IntVal(int val)) return val;
        throw new RuntimeException("number expected [Value]");
    }

    static boolean asBool(Value v) {
        if (v instanceof BoolVal(boolean val)) return val;
        throw new RuntimeException("boolean expected [Value]");
    }
}
