package b7;

/* loaded from: classes.dex */
public abstract class u0<T> extends kotlinx.coroutines.scheduling.i {

    /* renamed from: i, reason: collision with root package name */
    public int f3027i;

    public u0(int i8) {
        this.f3027i = i8;
    }

    public void b(Object obj, Throwable th) {
    }

    public abstract n6.d<T> d();

    public Throwable e(Object obj) {
        z zVar = obj instanceof z ? (z) obj : null;
        if (zVar == null) {
            return null;
        }
        return zVar.f3061a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(Object obj) {
        return obj;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            k6.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.i.c(th);
        i0.a(d().getContext(), new p0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object l();

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7 A[Catch: all -> 0x00d4, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {all -> 0x00d4, blocks: (B:13:0x0019, B:15:0x0030, B:40:0x00a1, B:42:0x00a7, B:50:0x00ca, B:53:0x00d3, B:52:0x00d0, B:18:0x0036, B:20:0x0044, B:22:0x004c, B:25:0x0058, B:27:0x005e, B:29:0x006d, B:32:0x0072, B:33:0x0079, B:34:0x0081, B:38:0x009d, B:36:0x0087, B:37:0x0092), top: B:65:0x0019, inners: #3 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r10 = this;
            boolean r0 = b7.q0.a()
            if (r0 == 0) goto L17
            int r0 = r10.f3027i
            r1 = -1
            if (r0 == r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L11
            goto L17
        L11:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L17:
            kotlinx.coroutines.scheduling.j r0 = r10.f14166h
            n6.d r1 = r10.d()     // Catch: java.lang.Throwable -> Ld4
            kotlinx.coroutines.internal.f r1 = (kotlinx.coroutines.internal.f) r1     // Catch: java.lang.Throwable -> Ld4
            n6.d<T> r2 = r1.f14077k     // Catch: java.lang.Throwable -> Ld4
            java.lang.Object r1 = r1.f14079m     // Catch: java.lang.Throwable -> Ld4
            n6.g r3 = r2.getContext()     // Catch: java.lang.Throwable -> Ld4
            java.lang.Object r1 = kotlinx.coroutines.internal.c0.c(r3, r1)     // Catch: java.lang.Throwable -> Ld4
            kotlinx.coroutines.internal.y r4 = kotlinx.coroutines.internal.c0.f14065a     // Catch: java.lang.Throwable -> Ld4
            r5 = 0
            if (r1 == r4) goto L35
            b7.i2 r4 = b7.f0.e(r2, r3, r1)     // Catch: java.lang.Throwable -> Ld4
            goto L36
        L35:
            r4 = r5
        L36:
            n6.g r6 = r2.getContext()     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r7 = r10.l()     // Catch: java.lang.Throwable -> Lc7
            java.lang.Throwable r8 = r10.e(r7)     // Catch: java.lang.Throwable -> Lc7
            if (r8 != 0) goto L55
            int r9 = r10.f3027i     // Catch: java.lang.Throwable -> Lc7
            boolean r9 = b7.v0.b(r9)     // Catch: java.lang.Throwable -> Lc7
            if (r9 == 0) goto L55
            b7.p1$b r9 = b7.p1.f3013c     // Catch: java.lang.Throwable -> Lc7
            n6.g$b r6 = r6.get(r9)     // Catch: java.lang.Throwable -> Lc7
            b7.p1 r6 = (b7.p1) r6     // Catch: java.lang.Throwable -> Lc7
            goto L56
        L55:
            r6 = r5
        L56:
            if (r6 == 0) goto L85
            boolean r9 = r6.b()     // Catch: java.lang.Throwable -> Lc7
            if (r9 != 0) goto L85
            java.util.concurrent.CancellationException r6 = r6.h()     // Catch: java.lang.Throwable -> Lc7
            r10.b(r7, r6)     // Catch: java.lang.Throwable -> Lc7
            k6.l$a r7 = k6.l.f14028g     // Catch: java.lang.Throwable -> Lc7
            boolean r7 = b7.q0.d()     // Catch: java.lang.Throwable -> Lc7
            if (r7 == 0) goto L79
            boolean r7 = r2 instanceof kotlin.coroutines.jvm.internal.e     // Catch: java.lang.Throwable -> Lc7
            if (r7 != 0) goto L72
            goto L79
        L72:
            r7 = r2
            kotlin.coroutines.jvm.internal.e r7 = (kotlin.coroutines.jvm.internal.e) r7     // Catch: java.lang.Throwable -> Lc7
            java.lang.Throwable r6 = kotlinx.coroutines.internal.x.a(r6, r7)     // Catch: java.lang.Throwable -> Lc7
        L79:
            java.lang.Object r6 = k6.m.a(r6)     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r6 = k6.l.a(r6)     // Catch: java.lang.Throwable -> Lc7
        L81:
            r2.resumeWith(r6)     // Catch: java.lang.Throwable -> Lc7
            goto L9d
        L85:
            if (r8 == 0) goto L92
            k6.l$a r6 = k6.l.f14028g     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r6 = k6.m.a(r8)     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r6 = k6.l.a(r6)     // Catch: java.lang.Throwable -> Lc7
            goto L81
        L92:
            java.lang.Object r6 = r10.f(r7)     // Catch: java.lang.Throwable -> Lc7
            k6.l$a r7 = k6.l.f14028g     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r6 = k6.l.a(r6)     // Catch: java.lang.Throwable -> Lc7
            goto L81
        L9d:
            k6.r r2 = k6.r.f14034a     // Catch: java.lang.Throwable -> Lc7
            if (r4 == 0) goto La7
            boolean r4 = r4.x0()     // Catch: java.lang.Throwable -> Ld4
            if (r4 == 0) goto Laa
        La7:
            kotlinx.coroutines.internal.c0.a(r3, r1)     // Catch: java.lang.Throwable -> Ld4
        Laa:
            k6.l$a r1 = k6.l.f14028g     // Catch: java.lang.Throwable -> Lb4
            r0.a()     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r0 = k6.l.a(r2)     // Catch: java.lang.Throwable -> Lb4
            goto Lbf
        Lb4:
            r0 = move-exception
            k6.l$a r1 = k6.l.f14028g
            java.lang.Object r0 = k6.m.a(r0)
            java.lang.Object r0 = k6.l.a(r0)
        Lbf:
            java.lang.Throwable r0 = k6.l.b(r0)
            r10.h(r5, r0)
            goto Lf3
        Lc7:
            r2 = move-exception
            if (r4 == 0) goto Ld0
            boolean r4 = r4.x0()     // Catch: java.lang.Throwable -> Ld4
            if (r4 == 0) goto Ld3
        Ld0:
            kotlinx.coroutines.internal.c0.a(r3, r1)     // Catch: java.lang.Throwable -> Ld4
        Ld3:
            throw r2     // Catch: java.lang.Throwable -> Ld4
        Ld4:
            r1 = move-exception
            k6.l$a r2 = k6.l.f14028g     // Catch: java.lang.Throwable -> Le1
            r0.a()     // Catch: java.lang.Throwable -> Le1
            k6.r r0 = k6.r.f14034a     // Catch: java.lang.Throwable -> Le1
            java.lang.Object r0 = k6.l.a(r0)     // Catch: java.lang.Throwable -> Le1
            goto Lec
        Le1:
            r0 = move-exception
            k6.l$a r2 = k6.l.f14028g
            java.lang.Object r0 = k6.m.a(r0)
            java.lang.Object r0 = k6.l.a(r0)
        Lec:
            java.lang.Throwable r0 = k6.l.b(r0)
            r10.h(r1, r0)
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.u0.run():void");
    }
}
