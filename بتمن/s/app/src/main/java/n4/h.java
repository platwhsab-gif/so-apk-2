package n4;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class h {
    public static Map<String, Object> a(f fVar) {
        l4.d dVarD = fVar.d();
        if (dVarD == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("sql", dVarD.e());
        map.put("arguments", dVarD.d());
        return map;
    }
}
