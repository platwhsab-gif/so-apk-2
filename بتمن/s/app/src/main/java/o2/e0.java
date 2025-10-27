package o2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, String> f15160a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Map<String, String> f15161b;

    public synchronized void a(Map<String, String> map) {
        this.f15161b = null;
        this.f15160a.clear();
        this.f15160a.putAll(map);
    }

    public synchronized Map<String, String> b() {
        if (this.f15161b == null) {
            this.f15161b = Collections.unmodifiableMap(new HashMap(this.f15160a));
        }
        return this.f15161b;
    }
}
