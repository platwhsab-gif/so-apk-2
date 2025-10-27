package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class n1 implements Callable<zzaga> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f6925a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzagc f6926b;

    n1(zzagc zzagcVar, Context context) {
        this.f6926b = zzagcVar;
        this.f6925a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzaga call() throws java.lang.Exception {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzagc r0 = r6.f6926b
            java.util.WeakHashMap r0 = com.google.android.gms.internal.ads.zzagc.a(r0)
            android.content.Context r1 = r6.f6925a
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.ads.o1 r0 = (com.google.android.gms.internal.ads.o1) r0
            if (r0 == 0) goto L54
            long r1 = r0.f6955a
            com.google.android.gms.internal.ads.zzna<java.lang.Long> r3 = com.google.android.gms.internal.ads.zznk.W1
            com.google.android.gms.internal.ads.zzni r4 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r3 = r4.c(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r1 = r1 + r3
            com.google.android.gms.common.util.Clock r3 = com.google.android.gms.ads.internal.zzbv.m()
            long r3 = r3.b()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L31
            r1 = 1
            goto L32
        L31:
            r1 = 0
        L32:
            if (r1 != 0) goto L54
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r1 = com.google.android.gms.internal.ads.zznk.V1
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r1 = r2.c(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L54
            com.google.android.gms.internal.ads.zzagb r1 = new com.google.android.gms.internal.ads.zzagb
            android.content.Context r2 = r6.f6925a
            com.google.android.gms.internal.ads.zzaga r0 = r0.f6956b
            r1.<init>(r2, r0)
            com.google.android.gms.internal.ads.zzaga r0 = r1.f()
            goto L5f
        L54:
            com.google.android.gms.internal.ads.zzagb r0 = new com.google.android.gms.internal.ads.zzagb
            android.content.Context r1 = r6.f6925a
            r0.<init>(r1)
            com.google.android.gms.internal.ads.zzaga r0 = r0.f()
        L5f:
            com.google.android.gms.internal.ads.zzagc r1 = r6.f6926b
            java.util.WeakHashMap r1 = com.google.android.gms.internal.ads.zzagc.a(r1)
            android.content.Context r2 = r6.f6925a
            com.google.android.gms.internal.ads.o1 r3 = new com.google.android.gms.internal.ads.o1
            com.google.android.gms.internal.ads.zzagc r4 = r6.f6926b
            r3.<init>(r4, r0)
            r1.put(r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.n1.call():java.lang.Object");
    }
}
