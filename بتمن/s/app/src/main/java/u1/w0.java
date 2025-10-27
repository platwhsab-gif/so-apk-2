package u1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import v0.i;
import v0.r1;

/* loaded from: classes.dex */
public final class w0 implements v0.i {

    /* renamed from: l, reason: collision with root package name */
    public static final i.a<w0> f17019l = new i.a() { // from class: u1.v0
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return w0.e(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f17020g;

    /* renamed from: h, reason: collision with root package name */
    public final String f17021h;

    /* renamed from: i, reason: collision with root package name */
    public final int f17022i;

    /* renamed from: j, reason: collision with root package name */
    private final r1[] f17023j;

    /* renamed from: k, reason: collision with root package name */
    private int f17024k;

    public w0(String str, r1... r1VarArr) {
        p2.a.a(r1VarArr.length > 0);
        this.f17021h = str;
        this.f17023j = r1VarArr;
        this.f17020g = r1VarArr.length;
        int iK = p2.v.k(r1VarArr[0].f17538r);
        this.f17022i = iK == -1 ? p2.v.k(r1VarArr[0].f17537q) : iK;
        i();
    }

    public w0(r1... r1VarArr) {
        this("", r1VarArr);
    }

    private static String d(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ w0 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d(0));
        return new w0(bundle.getString(d(1), ""), (r1[]) (parcelableArrayList == null ? com.google.common.collect.q.r() : p2.c.b(r1.N, parcelableArrayList)).toArray(new r1[0]));
    }

    private static void f(String str, String str2, String str3, int i8) {
        p2.r.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i8 + ")"));
    }

    private static String g(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int h(int i8) {
        return i8 | 16384;
    }

    private void i() {
        String strG = g(this.f17023j[0].f17529i);
        int iH = h(this.f17023j[0].f17531k);
        int i8 = 1;
        while (true) {
            r1[] r1VarArr = this.f17023j;
            if (i8 >= r1VarArr.length) {
                return;
            }
            if (!strG.equals(g(r1VarArr[i8].f17529i))) {
                r1[] r1VarArr2 = this.f17023j;
                f("languages", r1VarArr2[0].f17529i, r1VarArr2[i8].f17529i, i8);
                return;
            } else {
                if (iH != h(this.f17023j[i8].f17531k)) {
                    f("role flags", Integer.toBinaryString(this.f17023j[0].f17531k), Integer.toBinaryString(this.f17023j[i8].f17531k), i8);
                    return;
                }
                i8++;
            }
        }
    }

    public r1 b(int i8) {
        return this.f17023j[i8];
    }

    public int c(r1 r1Var) {
        int i8 = 0;
        while (true) {
            r1[] r1VarArr = this.f17023j;
            if (i8 >= r1VarArr.length) {
                return -1;
            }
            if (r1Var == r1VarArr[i8]) {
                return i8;
            }
            i8++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w0.class != obj.getClass()) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f17021h.equals(w0Var.f17021h) && Arrays.equals(this.f17023j, w0Var.f17023j);
    }

    public int hashCode() {
        if (this.f17024k == 0) {
            this.f17024k = ((527 + this.f17021h.hashCode()) * 31) + Arrays.hashCode(this.f17023j);
        }
        return this.f17024k;
    }
}
