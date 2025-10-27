package p2;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f15850a;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f15851a = new SparseBooleanArray();

        /* renamed from: b, reason: collision with root package name */
        private boolean f15852b;

        public b a(int i8) {
            p2.a.f(!this.f15852b);
            this.f15851a.append(i8, true);
            return this;
        }

        public b b(l lVar) {
            for (int i8 = 0; i8 < lVar.c(); i8++) {
                a(lVar.b(i8));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i8 : iArr) {
                a(i8);
            }
            return this;
        }

        public b d(int i8, boolean z8) {
            return z8 ? a(i8) : this;
        }

        public l e() {
            p2.a.f(!this.f15852b);
            this.f15852b = true;
            return new l(this.f15851a);
        }
    }

    private l(SparseBooleanArray sparseBooleanArray) {
        this.f15850a = sparseBooleanArray;
    }

    public boolean a(int i8) {
        return this.f15850a.get(i8);
    }

    public int b(int i8) {
        p2.a.c(i8, 0, c());
        return this.f15850a.keyAt(i8);
    }

    public int c() {
        return this.f15850a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (m0.f15859a >= 24) {
            return this.f15850a.equals(lVar.f15850a);
        }
        if (c() != lVar.c()) {
            return false;
        }
        for (int i8 = 0; i8 < c(); i8++) {
            if (b(i8) != lVar.b(i8)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (m0.f15859a >= 24) {
            return this.f15850a.hashCode();
        }
        int iC = c();
        for (int i8 = 0; i8 < c(); i8++) {
            iC = (iC * 31) + b(i8);
        }
        return iC;
    }
}
