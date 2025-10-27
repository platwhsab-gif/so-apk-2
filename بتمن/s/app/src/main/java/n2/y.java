package n2;

import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import u1.w0;
import v0.i;

/* loaded from: classes.dex */
public final class y implements v0.i {

    /* renamed from: i, reason: collision with root package name */
    public static final i.a<y> f15020i = new i.a() { // from class: n2.x
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return y.d(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final w0 f15021g;

    /* renamed from: h, reason: collision with root package name */
    public final com.google.common.collect.q<Integer> f15022h;

    public y(w0 w0Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= w0Var.f17020g)) {
            throw new IndexOutOfBoundsException();
        }
        this.f15021g = w0Var;
        this.f15022h = com.google.common.collect.q.n(list);
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y d(Bundle bundle) {
        return new y((w0) w0.f17019l.a((Bundle) p2.a.e(bundle.getBundle(c(0)))), u2.d.c((int[]) p2.a.e(bundle.getIntArray(c(1)))));
    }

    public int b() {
        return this.f15021g.f17022i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.f15021g.equals(yVar.f15021g) && this.f15022h.equals(yVar.f15022h);
    }

    public int hashCode() {
        return this.f15021g.hashCode() + (this.f15022h.hashCode() * 31);
    }
}
