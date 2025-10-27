package kotlinx.coroutines.internal;

import b7.q0;
import java.lang.Comparable;
import java.util.Arrays;
import kotlinx.coroutines.internal.e0;

/* loaded from: classes.dex */
public class d0<T extends e0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;

    /* renamed from: a, reason: collision with root package name */
    private T[] f14073a;

    private final T[] f() {
        T[] tArr = this.f14073a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new e0[4];
            this.f14073a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        kotlin.jvm.internal.i.d(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((e0[]) objArrCopyOf);
        this.f14073a = tArr3;
        return tArr3;
    }

    private final void j(int i8) {
        this._size = i8;
    }

    private final void k(int i8) {
        while (true) {
            int i9 = (i8 * 2) + 1;
            if (i9 >= c()) {
                return;
            }
            T[] tArr = this.f14073a;
            kotlin.jvm.internal.i.c(tArr);
            int i10 = i9 + 1;
            if (i10 < c()) {
                T t8 = tArr[i10];
                kotlin.jvm.internal.i.c(t8);
                T t9 = tArr[i9];
                kotlin.jvm.internal.i.c(t9);
                if (((Comparable) t8).compareTo(t9) < 0) {
                    i9 = i10;
                }
            }
            T t10 = tArr[i8];
            kotlin.jvm.internal.i.c(t10);
            T t11 = tArr[i9];
            kotlin.jvm.internal.i.c(t11);
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            m(i8, i9);
            i8 = i9;
        }
    }

    private final void l(int i8) {
        while (i8 > 0) {
            T[] tArr = this.f14073a;
            kotlin.jvm.internal.i.c(tArr);
            int i9 = (i8 - 1) / 2;
            T t8 = tArr[i9];
            kotlin.jvm.internal.i.c(t8);
            T t9 = tArr[i8];
            kotlin.jvm.internal.i.c(t9);
            if (((Comparable) t8).compareTo(t9) <= 0) {
                return;
            }
            m(i8, i9);
            i8 = i9;
        }
    }

    private final void m(int i8, int i9) {
        T[] tArr = this.f14073a;
        kotlin.jvm.internal.i.c(tArr);
        T t8 = tArr[i9];
        kotlin.jvm.internal.i.c(t8);
        T t9 = tArr[i8];
        kotlin.jvm.internal.i.c(t9);
        tArr[i8] = t8;
        tArr[i9] = t9;
        t8.j(i8);
        t9.j(i9);
    }

    public final void a(T t8) {
        if (q0.a()) {
            if (!(t8.h() == null)) {
                throw new AssertionError();
            }
        }
        t8.a(this);
        e0[] e0VarArrF = f();
        int iC = c();
        j(iC + 1);
        e0VarArrF[iC] = t8;
        t8.j(iC);
        l(iC);
    }

    public final T b() {
        T[] tArr = this.f14073a;
        if (tArr == null) {
            return null;
        }
        return tArr[0];
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final T e() {
        T t8;
        synchronized (this) {
            t8 = (T) b();
        }
        return t8;
    }

    public final boolean g(T t8) {
        boolean z8;
        synchronized (this) {
            z8 = true;
            if (t8.h() == null) {
                z8 = false;
            } else {
                int iK = t8.k();
                if (q0.a()) {
                    if (!(iK >= 0)) {
                        throw new AssertionError();
                    }
                }
                h(iK);
            }
        }
        return z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T h(int r8) {
        /*
            r7 = this;
            boolean r0 = b7.q0.a()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1a
            int r0 = r7.c()
            if (r0 <= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L14
            goto L1a
        L14:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L1a:
            T extends kotlinx.coroutines.internal.e0 & java.lang.Comparable<? super T>[] r0 = r7.f14073a
            kotlin.jvm.internal.i.c(r0)
            int r3 = r7.c()
            r4 = -1
            int r3 = r3 + r4
            r7.j(r3)
            int r3 = r7.c()
            if (r8 >= r3) goto L57
            int r3 = r7.c()
            r7.m(r8, r3)
            int r3 = r8 + (-1)
            int r3 = r3 / 2
            if (r8 <= 0) goto L54
            r5 = r0[r8]
            kotlin.jvm.internal.i.c(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            r6 = r0[r3]
            kotlin.jvm.internal.i.c(r6)
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L54
            r7.m(r8, r3)
            r7.l(r3)
            goto L57
        L54:
            r7.k(r8)
        L57:
            int r8 = r7.c()
            r8 = r0[r8]
            kotlin.jvm.internal.i.c(r8)
            boolean r3 = b7.q0.a()
            if (r3 == 0) goto L76
            kotlinx.coroutines.internal.d0 r3 = r8.h()
            if (r3 != r7) goto L6d
            r1 = 1
        L6d:
            if (r1 == 0) goto L70
            goto L76
        L70:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L76:
            r1 = 0
            r8.a(r1)
            r8.j(r4)
            int r2 = r7.c()
            r0[r2] = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.d0.h(int):kotlinx.coroutines.internal.e0");
    }

    public final T i() {
        T t8;
        synchronized (this) {
            t8 = c() > 0 ? (T) h(0) : null;
        }
        return t8;
    }
}
