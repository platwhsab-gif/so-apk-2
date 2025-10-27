package l5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class g implements f {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, e> f14353a = new HashMap();

    g() {
    }

    @Override // l5.f
    public boolean a(String str, e eVar) {
        if (this.f14353a.containsKey(str)) {
            return false;
        }
        this.f14353a.put(str, eVar);
        return true;
    }

    e b(String str) {
        return this.f14353a.get(str);
    }
}
