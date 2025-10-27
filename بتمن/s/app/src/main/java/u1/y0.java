package u1;

import android.os.Bundle;
import java.util.ArrayList;
import v0.i;

/* loaded from: classes.dex */
public final class y0 implements v0.i {

    /* renamed from: j, reason: collision with root package name */
    public static final y0 f17030j = new y0(new w0[0]);

    /* renamed from: k, reason: collision with root package name */
    public static final i.a<y0> f17031k = new i.a() { // from class: u1.x0
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return y0.e(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f17032g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.common.collect.q<w0> f17033h;

    /* renamed from: i, reason: collision with root package name */
    private int f17034i;

    public y0(w0... w0VarArr) {
        this.f17033h = com.google.common.collect.q.o(w0VarArr);
        this.f17032g = w0VarArr.length;
        f();
    }

    private static String d(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y0 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d(0));
        return parcelableArrayList == null ? new y0(new w0[0]) : new y0((w0[]) p2.c.b(w0.f17019l, parcelableArrayList).toArray(new w0[0]));
    }

    private void f() {
        int i8 = 0;
        while (i8 < this.f17033h.size()) {
            int i9 = i8 + 1;
            for (int i10 = i9; i10 < this.f17033h.size(); i10++) {
                if (this.f17033h.get(i8).equals(this.f17033h.get(i10))) {
                    p2.r.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i8 = i9;
        }
    }

    public w0 b(int i8) {
        return this.f17033h.get(i8);
    }

    public int c(w0 w0Var) {
        int iIndexOf = this.f17033h.indexOf(w0Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y0.class != obj.getClass()) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f17032g == y0Var.f17032g && this.f17033h.equals(y0Var.f17033h);
    }

    public int hashCode() {
        if (this.f17034i == 0) {
            this.f17034i = this.f17033h.hashCode();
        }
        return this.f17034i;
    }
}
