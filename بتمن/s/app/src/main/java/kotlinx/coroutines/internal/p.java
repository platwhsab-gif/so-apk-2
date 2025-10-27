package kotlinx.coroutines.internal;

import b7.q0;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class p<E> {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* renamed from: a, reason: collision with root package name */
    private final int f14109a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14110b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14111c;

    /* renamed from: d, reason: collision with root package name */
    private /* synthetic */ AtomicReferenceArray f14112d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f14105e = new a(null);

    /* renamed from: h, reason: collision with root package name */
    public static final y f14108h = new y("REMOVE_FROZEN");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14106f = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_next");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14107g = AtomicLongFieldUpdater.newUpdater(p.class, "_state");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }

        public final int a(long j8) {
            return (j8 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j8, int i8) {
            return d(j8, 1073741823L) | (i8 << 0);
        }

        public final long c(long j8, int i8) {
            return d(j8, 1152921503533105152L) | (i8 << 30);
        }

        public final long d(long j8, long j9) {
            return j8 & (j9 ^ (-1));
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f14113a;

        public b(int i8) {
            this.f14113a = i8;
        }
    }

    public p(int i8, boolean z8) {
        this.f14109a = i8;
        this.f14110b = z8;
        int i9 = i8 - 1;
        this.f14111c = i9;
        this.f14112d = new AtomicReferenceArray(i8);
        if (!(i9 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i8 & i9) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final p<E> b(long j8) {
        p<E> pVar = new p<>(this.f14109a * 2, this.f14110b);
        int i8 = (int) ((1073741823 & j8) >> 0);
        int i9 = (int) ((1152921503533105152L & j8) >> 30);
        while (true) {
            int i10 = this.f14111c;
            if ((i8 & i10) == (i9 & i10)) {
                pVar._state = f14105e.d(j8, 1152921504606846976L);
                return pVar;
            }
            Object bVar = this.f14112d.get(i10 & i8);
            if (bVar == null) {
                bVar = new b(i8);
            }
            pVar.f14112d.set(pVar.f14111c & i8, bVar);
            i8++;
        }
    }

    private final p<E> c(long j8) {
        while (true) {
            p<E> pVar = (p) this._next;
            if (pVar != null) {
                return pVar;
            }
            b7.l.a(f14106f, this, null, b(j8));
        }
    }

    private final p<E> e(int i8, E e8) {
        Object obj = this.f14112d.get(this.f14111c & i8);
        if (!(obj instanceof b) || ((b) obj).f14113a != i8) {
            return null;
        }
        this.f14112d.set(i8 & this.f14111c, e8);
        return this;
    }

    private final long h() {
        long j8;
        long j9;
        do {
            j8 = this._state;
            if ((j8 & 1152921504606846976L) != 0) {
                return j8;
            }
            j9 = j8 | 1152921504606846976L;
        } while (!f14107g.compareAndSet(this, j8, j9));
        return j9;
    }

    private final p<E> k(int i8, int i9) {
        long j8;
        a aVar;
        int i10;
        do {
            j8 = this._state;
            aVar = f14105e;
            i10 = (int) ((1073741823 & j8) >> 0);
            if (q0.a()) {
                if (!(i10 == i8)) {
                    throw new AssertionError();
                }
            }
            if ((1152921504606846976L & j8) != 0) {
                return i();
            }
        } while (!f14107g.compareAndSet(this, j8, aVar.b(j8, i9)));
        this.f14112d.set(this.f14111c & i10, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(E r14) {
        /*
            r13 = this;
        L0:
            long r2 = r13._state
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 == 0) goto L12
            kotlinx.coroutines.internal.p$a r14 = kotlinx.coroutines.internal.p.f14105e
            int r14 = r14.a(r2)
            return r14
        L12:
            kotlinx.coroutines.internal.p$a r0 = kotlinx.coroutines.internal.p.f14105e
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            r8 = 0
            long r4 = r4 >> r8
            int r1 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r9 = 30
            long r4 = r4 >> r9
            int r9 = (int) r4
            int r10 = r13.f14111c
            int r4 = r9 + 2
            r4 = r4 & r10
            r5 = r1 & r10
            r11 = 1
            if (r4 != r5) goto L30
            return r11
        L30:
            boolean r4 = r13.f14110b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 != 0) goto L4f
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r13.f14112d
            r12 = r9 & r10
            java.lang.Object r4 = r4.get(r12)
            if (r4 == 0) goto L4f
            int r0 = r13.f14109a
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 < r2) goto L4e
            int r9 = r9 - r1
            r1 = r9 & r5
            int r0 = r0 >> 1
            if (r1 <= r0) goto L0
        L4e:
            return r11
        L4f:
            int r1 = r9 + 1
            r1 = r1 & r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = kotlinx.coroutines.internal.p.f14107g
            long r11 = r0.c(r2, r1)
            r0 = r4
            r1 = r13
            r4 = r11
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r13.f14112d
            r1 = r9 & r10
            r0.set(r1, r14)
            r0 = r13
        L69:
            long r1 = r0._state
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L73
            goto L7d
        L73:
            kotlinx.coroutines.internal.p r0 = r0.i()
            kotlinx.coroutines.internal.p r0 = r0.e(r9, r14)
            if (r0 != 0) goto L69
        L7d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.p.a(java.lang.Object):int");
    }

    public final boolean d() {
        long j8;
        do {
            j8 = this._state;
            if ((j8 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j8) != 0) {
                return false;
            }
        } while (!f14107g.compareAndSet(this, j8, j8 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j8 = this._state;
        return 1073741823 & (((int) ((j8 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j8) >> 0)));
    }

    public final boolean g() {
        long j8 = this._state;
        return ((int) ((1073741823 & j8) >> 0)) == ((int) ((j8 & 1152921503533105152L) >> 30));
    }

    public final p<E> i() {
        return c(h());
    }

    public final Object j() {
        while (true) {
            long j8 = this._state;
            if ((1152921504606846976L & j8) != 0) {
                return f14108h;
            }
            a aVar = f14105e;
            int i8 = (int) ((1073741823 & j8) >> 0);
            int i9 = (int) ((1152921503533105152L & j8) >> 30);
            int i10 = this.f14111c;
            if ((i9 & i10) == (i8 & i10)) {
                return null;
            }
            Object obj = this.f14112d.get(i10 & i8);
            if (obj == null) {
                if (this.f14110b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i11 = (i8 + 1) & 1073741823;
                if (f14107g.compareAndSet(this, j8, aVar.b(j8, i11))) {
                    this.f14112d.set(this.f14111c & i8, null);
                    return obj;
                }
                if (this.f14110b) {
                    p<E> pVarK = this;
                    do {
                        pVarK = pVarK.k(i8, i11);
                    } while (pVarK != null);
                    return obj;
                }
            }
        }
    }
}
