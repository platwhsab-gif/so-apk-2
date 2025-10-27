package androidx.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class MethodCallsLogger {
    private Map<String, Integer> mCalledMethods = new HashMap();

    public boolean approveCall(String str, int i8) {
        Integer num = this.mCalledMethods.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z8 = (iIntValue & i8) != 0;
        this.mCalledMethods.put(str, Integer.valueOf(i8 | iIntValue));
        return !z8;
    }
}
