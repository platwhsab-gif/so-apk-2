package n7;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.d0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Set<d0> f15071a = new LinkedHashSet();

    public synchronized void a(d0 d0Var) {
        this.f15071a.remove(d0Var);
    }

    public synchronized void b(d0 d0Var) {
        this.f15071a.add(d0Var);
    }

    public synchronized boolean c(d0 d0Var) {
        return this.f15071a.contains(d0Var);
    }
}
