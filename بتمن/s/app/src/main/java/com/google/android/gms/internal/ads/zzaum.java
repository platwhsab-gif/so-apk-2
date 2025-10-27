package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public final class zzaum<P> {

    /* renamed from: c, reason: collision with root package name */
    private static final Charset f8386c = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentMap<String, List<zzaun<P>>> f8387a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    private zzaun<P> f8388b;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final com.google.android.gms.internal.ads.zzaun<P> a(P r6, com.google.android.gms.internal.ads.zzaxr.zzb r7) throws java.security.GeneralSecurityException {
        /*
            r5 = this;
            com.google.android.gms.internal.ads.zzaun r0 = new com.google.android.gms.internal.ads.zzaun
            int[] r1 = com.google.android.gms.internal.ads.b7.f6486a
            com.google.android.gms.internal.ads.zzayd r2 = r7.A()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 5
            r3 = 1
            if (r1 == r3) goto L2f
            r4 = 2
            if (r1 == r4) goto L2f
            r4 = 3
            if (r1 == r4) goto L26
            r2 = 4
            if (r1 != r2) goto L1e
            byte[] r1 = com.google.android.gms.internal.ads.zzauc.f8383a
            goto L44
        L1e:
            java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
            java.lang.String r7 = "unknown output prefix type"
            r6.<init>(r7)
            throw r6
        L26:
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteBuffer r1 = r1.put(r3)
            goto L38
        L2f:
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r2)
            r2 = 0
            java.nio.ByteBuffer r1 = r1.put(r2)
        L38:
            int r2 = r7.z()
            java.nio.ByteBuffer r1 = r1.putInt(r2)
            byte[] r1 = r1.array()
        L44:
            com.google.android.gms.internal.ads.zzaxl r2 = r7.y()
            com.google.android.gms.internal.ads.zzayd r7 = r7.A()
            r0.<init>(r6, r1, r2, r7)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r0)
            java.lang.String r7 = new java.lang.String
            byte[] r1 = r0.b()
            java.nio.charset.Charset r2 = com.google.android.gms.internal.ads.zzaum.f8386c
            r7.<init>(r1, r2)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<com.google.android.gms.internal.ads.zzaun<P>>> r1 = r5.f8387a
            java.util.List r6 = java.util.Collections.unmodifiableList(r6)
            java.lang.Object r6 = r1.put(r7, r6)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L84
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r6)
            r1.add(r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<com.google.android.gms.internal.ads.zzaun<P>>> r6 = r5.f8387a
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r6.put(r7, r1)
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaum.a(java.lang.Object, com.google.android.gms.internal.ads.zzaxr$zzb):com.google.android.gms.internal.ads.zzaun");
    }

    protected final void b(zzaun<P> zzaunVar) {
        this.f8388b = zzaunVar;
    }

    public final zzaun<P> c() {
        return this.f8388b;
    }
}
