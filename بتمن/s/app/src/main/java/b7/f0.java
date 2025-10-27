package b7;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f2980a;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r0.equals("on") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r0.equals("") != false) goto L21;
     */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.scheduler"
            java.lang.String r0 = kotlinx.coroutines.internal.z.d(r0)
            if (r0 == 0) goto L53
            int r1 = r0.hashCode()
            if (r1 == 0) goto L2a
            r2 = 3551(0xddf, float:4.976E-42)
            if (r1 == r2) goto L21
            r2 = 109935(0x1ad6f, float:1.54052E-40)
            if (r1 != r2) goto L33
            java.lang.String r1 = "off"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L33
            r0 = 0
            goto L54
        L21:
            java.lang.String r1 = "on"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L33
            goto L53
        L2a:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L33
            goto L53
        L33:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "System property 'kotlinx.coroutines.scheduler' has unrecognized value '"
            r1.append(r2)
            r1.append(r0)
            r0 = 39
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L53:
            r0 = 1
        L54:
            b7.f0.f2980a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.f0.<clinit>():void");
    }

    public static final g0 a() {
        return f2980a ? kotlinx.coroutines.scheduling.b.f14149n : w.f3030i;
    }

    public static final String b(n6.g gVar) {
        k0 k0Var;
        String strM;
        if (!q0.c() || (k0Var = (k0) gVar.get(k0.f2994h)) == null) {
            return null;
        }
        l0 l0Var = (l0) gVar.get(l0.f2998h);
        String str = "coroutine";
        if (l0Var != null && (strM = l0Var.M()) != null) {
            str = strM;
        }
        return str + '#' + k0Var.M();
    }

    public static final n6.g c(m0 m0Var, n6.g gVar) {
        n6.g gVarPlus = m0Var.d().plus(gVar);
        n6.g gVarPlus2 = q0.c() ? gVarPlus.plus(new k0(q0.b().incrementAndGet())) : gVarPlus;
        return (gVarPlus == x0.a() || gVarPlus.get(n6.e.f15048f) != null) ? gVarPlus2 : gVarPlus2.plus(x0.a());
    }

    public static final i2<?> d(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof t0) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof i2) {
                return (i2) eVar;
            }
        }
        return null;
    }

    public static final i2<?> e(n6.d<?> dVar, n6.g gVar, Object obj) {
        if (!(dVar instanceof kotlin.coroutines.jvm.internal.e)) {
            return null;
        }
        if (!(gVar.get(j2.f2993g) != null)) {
            return null;
        }
        i2<?> i2VarD = d((kotlin.coroutines.jvm.internal.e) dVar);
        if (i2VarD != null) {
            i2VarD.y0(gVar, obj);
        }
        return i2VarD;
    }
}
