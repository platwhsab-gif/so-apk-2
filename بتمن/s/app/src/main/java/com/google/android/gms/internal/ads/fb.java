package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
final class fb implements bc {

    /* renamed from: b, reason: collision with root package name */
    private static final nb f6618b = new gb();

    /* renamed from: a, reason: collision with root package name */
    private final nb f6619a;

    public fb() {
        this(new hb(va.c(), c()));
    }

    private fb(nb nbVar) {
        this.f6619a = (nb) zzbbq.e(nbVar, "messageInfoFactory");
    }

    private static boolean b(mb mbVar) {
        return mbVar.a() == zzbbo.zze.f8573i;
    }

    private static nb c() {
        try {
            return (nb) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f6618b;
        }
    }

    @Override // com.google.android.gms.internal.ads.bc
    public final <T> ac<T> a(Class<T> cls) {
        cc.M(cls);
        mb mbVarB = this.f6619a.b(cls);
        if (mbVarB.b()) {
            return zzbbo.class.isAssignableFrom(cls) ? qb.k(cc.l(), pa.b(), mbVarB.c()) : qb.k(cc.j(), pa.c(), mbVarB.c());
        }
        if (!zzbbo.class.isAssignableFrom(cls)) {
            boolean zB = b(mbVarB);
            rb rbVarA = tb.a();
            ab abVarC = ab.c();
            return zB ? pb.t(cls, mbVarB, rbVarA, abVarC, cc.j(), pa.c(), lb.a()) : pb.t(cls, mbVarB, rbVarA, abVarC, cc.k(), null, lb.a());
        }
        boolean zB2 = b(mbVarB);
        rb rbVarB = tb.b();
        ab abVarD = ab.d();
        rc<?, ?> rcVarL = cc.l();
        return zB2 ? pb.t(cls, mbVarB, rbVarB, abVarD, rcVarL, pa.b(), lb.b()) : pb.t(cls, mbVarB, rbVarB, abVarD, rcVarL, null, lb.b());
    }
}
