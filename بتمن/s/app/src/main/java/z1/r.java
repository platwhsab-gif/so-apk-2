package z1;

import android.util.SparseArray;
import p2.i0;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final SparseArray<i0> f19339a = new SparseArray<>();

    public i0 a(int i8) {
        i0 i0Var = this.f19339a.get(i8);
        if (i0Var != null) {
            return i0Var;
        }
        i0 i0Var2 = new i0(9223372036854775806L);
        this.f19339a.put(i8, i0Var2);
        return i0Var2;
    }

    public void b() {
        this.f19339a.clear();
    }
}
