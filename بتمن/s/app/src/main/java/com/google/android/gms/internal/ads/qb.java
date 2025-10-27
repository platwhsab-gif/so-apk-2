package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class qb<T> implements ac<T> {

    /* renamed from: a, reason: collision with root package name */
    private final zzbcu f7043a;

    /* renamed from: b, reason: collision with root package name */
    private final rc<?, ?> f7044b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7045c;

    /* renamed from: d, reason: collision with root package name */
    private final na<?> f7046d;

    private qb(rc<?, ?> rcVar, na<?> naVar, zzbcu zzbcuVar) {
        this.f7044b = rcVar;
        this.f7045c = naVar.h(zzbcuVar);
        this.f7046d = naVar;
        this.f7043a = zzbcuVar;
    }

    static <T> qb<T> k(rc<?, ?> rcVar, na<?> naVar, zzbcu zzbcuVar) {
        return new qb<>(rcVar, naVar, zzbcuVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0061 A[EDGE_INSN: B:50:0x0061->B:27:0x0061 BREAK  A[LOOP:1: B:14:0x0032->B:53:0x0032], SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r8, byte[] r9, int r10, int r11, com.google.android.gms.internal.ads.v9 r12) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzbbo r8 = (com.google.android.gms.internal.ads.zzbbo) r8
            com.google.android.gms.internal.ads.zzbef r0 = r8.zzdtt
            com.google.android.gms.internal.ads.zzbef r1 = com.google.android.gms.internal.ads.zzbef.f()
            if (r0 != r1) goto L10
            com.google.android.gms.internal.ads.zzbef r0 = com.google.android.gms.internal.ads.zzbef.g()
            r8.zzdtt = r0
        L10:
            r8 = r0
        L11:
            if (r10 >= r11) goto L6b
            int r2 = com.google.android.gms.internal.ads.u9.e(r9, r10, r12)
            int r0 = r12.f7227a
            r10 = 11
            r1 = 2
            if (r0 == r10) goto L30
            r10 = r0 & 7
            if (r10 != r1) goto L2b
            r1 = r9
            r3 = r11
            r4 = r8
            r5 = r12
            int r10 = com.google.android.gms.internal.ads.u9.c(r0, r1, r2, r3, r4, r5)
            goto L11
        L2b:
            int r10 = com.google.android.gms.internal.ads.u9.a(r0, r9, r2, r11, r12)
            goto L11
        L30:
            r10 = 0
            r0 = 0
        L32:
            if (r2 >= r11) goto L61
            int r2 = com.google.android.gms.internal.ads.u9.e(r9, r2, r12)
            int r3 = r12.f7227a
            int r4 = r3 >>> 3
            r5 = r3 & 7
            if (r4 == r1) goto L4f
            r6 = 3
            if (r4 == r6) goto L44
            goto L58
        L44:
            if (r5 != r1) goto L58
            int r2 = com.google.android.gms.internal.ads.u9.k(r9, r2, r12)
            java.lang.Object r0 = r12.f7229c
            com.google.android.gms.internal.ads.zzbah r0 = (com.google.android.gms.internal.ads.zzbah) r0
            goto L32
        L4f:
            if (r5 != 0) goto L58
            int r2 = com.google.android.gms.internal.ads.u9.e(r9, r2, r12)
            int r10 = r12.f7227a
            goto L32
        L58:
            r4 = 12
            if (r3 == r4) goto L61
            int r2 = com.google.android.gms.internal.ads.u9.a(r3, r9, r2, r11, r12)
            goto L32
        L61:
            if (r0 == 0) goto L69
            int r10 = r10 << 3
            r10 = r10 | r1
            r8.i(r10, r0)
        L69:
            r10 = r2
            goto L11
        L6b:
            if (r10 != r11) goto L6e
            return
        L6e:
            com.google.android.gms.internal.ads.zzbbu r8 = com.google.android.gms.internal.ads.zzbbu.g()
            goto L74
        L73:
            throw r8
        L74:
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.qb.a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.ads.v9):void");
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final void b(T t8, T t9) {
        cc.h(this.f7044b, t8, t9);
        if (this.f7045c) {
            cc.f(this.f7046d, t8, t9);
        }
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final boolean c(T t8) {
        return this.f7046d.i(t8).d();
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final int d(T t8) {
        rc<?, ?> rcVar = this.f7044b;
        int i8 = rcVar.i(rcVar.g(t8)) + 0;
        return this.f7045c ? i8 + this.f7046d.i(t8).n() : i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(T r11, com.google.android.gms.internal.ads.zb r12, com.google.android.gms.internal.ads.zzbbb r13) throws java.io.IOException {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.rc<?, ?> r0 = r10.f7044b
            com.google.android.gms.internal.ads.na<?> r1 = r10.f7046d
            java.lang.Object r2 = r0.h(r11)
            com.google.android.gms.internal.ads.qa r3 = r1.j(r11)
        Lc:
            int r4 = r12.u()     // Catch: java.lang.Throwable -> L8e
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L19
            r0.o(r11, r2)
            return
        L19:
            int r4 = r12.L()     // Catch: java.lang.Throwable -> L8e
            r6 = 11
            if (r4 == r6) goto L3e
            r5 = r4 & 7
            r6 = 2
            if (r5 != r6) goto L39
            com.google.android.gms.internal.ads.zzbcu r5 = r10.f7043a     // Catch: java.lang.Throwable -> L8e
            int r4 = r4 >>> 3
            java.lang.Object r4 = r1.b(r13, r5, r4)     // Catch: java.lang.Throwable -> L8e
            if (r4 == 0) goto L34
            r1.e(r12, r4, r13, r3)     // Catch: java.lang.Throwable -> L8e
            goto L82
        L34:
            boolean r4 = r0.f(r2, r12)     // Catch: java.lang.Throwable -> L8e
            goto L83
        L39:
            boolean r4 = r12.x()     // Catch: java.lang.Throwable -> L8e
            goto L83
        L3e:
            r4 = 0
            r6 = 0
            r7 = r6
        L41:
            int r8 = r12.u()     // Catch: java.lang.Throwable -> L8e
            if (r8 == r5) goto L6f
            int r8 = r12.L()     // Catch: java.lang.Throwable -> L8e
            r9 = 16
            if (r8 != r9) goto L5a
            int r4 = r12.e()     // Catch: java.lang.Throwable -> L8e
            com.google.android.gms.internal.ads.zzbcu r6 = r10.f7043a     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r6 = r1.b(r13, r6, r4)     // Catch: java.lang.Throwable -> L8e
            goto L41
        L5a:
            r9 = 26
            if (r8 != r9) goto L69
            if (r6 == 0) goto L64
            r1.e(r12, r6, r13, r3)     // Catch: java.lang.Throwable -> L8e
            goto L41
        L64:
            com.google.android.gms.internal.ads.zzbah r7 = r12.K()     // Catch: java.lang.Throwable -> L8e
            goto L41
        L69:
            boolean r8 = r12.x()     // Catch: java.lang.Throwable -> L8e
            if (r8 != 0) goto L41
        L6f:
            int r5 = r12.L()     // Catch: java.lang.Throwable -> L8e
            r8 = 12
            if (r5 != r8) goto L89
            if (r7 == 0) goto L82
            if (r6 == 0) goto L7f
            r1.d(r7, r6, r13, r3)     // Catch: java.lang.Throwable -> L8e
            goto L82
        L7f:
            r0.b(r2, r4, r7)     // Catch: java.lang.Throwable -> L8e
        L82:
            r4 = 1
        L83:
            if (r4 != 0) goto Lc
            r0.o(r11, r2)
            return
        L89:
            com.google.android.gms.internal.ads.zzbbu r12 = com.google.android.gms.internal.ads.zzbbu.e()     // Catch: java.lang.Throwable -> L8e
            throw r12     // Catch: java.lang.Throwable -> L8e
        L8e:
            r12 = move-exception
            r0.o(r11, r2)
            goto L94
        L93:
            throw r12
        L94:
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.qb.e(java.lang.Object, com.google.android.gms.internal.ads.zb, com.google.android.gms.internal.ads.zzbbb):void");
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final boolean f(T t8, T t9) {
        if (!this.f7044b.g(t8).equals(this.f7044b.g(t9))) {
            return false;
        }
        if (this.f7045c) {
            return this.f7046d.i(t8).equals(this.f7046d.i(t9));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final void g(T t8, hd hdVar) throws IOException {
        Iterator itE = this.f7046d.i(t8).e();
        while (itE.hasNext()) {
            Map.Entry entry = (Map.Entry) itE.next();
            zzbbi zzbbiVar = (zzbbi) entry.getKey();
            if (zzbbiVar.i() != zzbex.MESSAGE || zzbbiVar.b() || zzbbiVar.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            hdVar.i(zzbbiVar.zzhq(), entry instanceof ya ? ((ya) entry).a().a() : entry.getValue());
        }
        rc<?, ?> rcVar = this.f7044b;
        rcVar.m(rcVar.g(t8), hdVar);
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final T h() {
        return (T) this.f7043a.g().o();
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final void i(T t8) {
        this.f7044b.q(t8);
        this.f7046d.k(t8);
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final int j(T t8) {
        int iHashCode = this.f7044b.g(t8).hashCode();
        return this.f7045c ? (iHashCode * 53) + this.f7046d.i(t8).hashCode() : iHashCode;
    }
}
