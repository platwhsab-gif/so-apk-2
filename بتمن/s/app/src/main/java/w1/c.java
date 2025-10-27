package w1;

import a1.e0;
import p2.r;
import u1.o0;
import w1.g;

/* loaded from: classes.dex */
public final class c implements g.b {

    /* renamed from: a, reason: collision with root package name */
    private final int[] f18235a;

    /* renamed from: b, reason: collision with root package name */
    private final o0[] f18236b;

    public c(int[] iArr, o0[] o0VarArr) {
        this.f18235a = iArr;
        this.f18236b = o0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f18236b.length];
        int i8 = 0;
        while (true) {
            o0[] o0VarArr = this.f18236b;
            if (i8 >= o0VarArr.length) {
                return iArr;
            }
            iArr[i8] = o0VarArr[i8].G();
            i8++;
        }
    }

    public void b(long j8) {
        for (o0 o0Var : this.f18236b) {
            o0Var.a0(j8);
        }
    }

    @Override // w1.g.b
    public e0 d(int i8, int i9) {
        int i10 = 0;
        while (true) {
            int[] iArr = this.f18235a;
            if (i10 >= iArr.length) {
                r.c("BaseMediaChunkOutput", "Unmatched track of type: " + i9);
                return new a1.k();
            }
            if (i9 == iArr[i10]) {
                return this.f18236b[i10];
            }
            i10++;
        }
    }
}
