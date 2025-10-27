package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
public final class zzacn implements zzacd<zzoo> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7531a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7532b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7533c;

    public zzacn(boolean z8, boolean z9, boolean z10) {
        this.f7531a = z8;
        this.f7532b = z9;
        this.f7533c = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1 A[PHI: r5
  0x00a1: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v3 java.lang.String), (r5v12 java.lang.String) binds: [B:7:0x0055, B:9:0x0067, B:15:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.zzacd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzpb a(com.google.android.gms.internal.ads.zzabv r22, org.json.JSONObject r23) throws java.util.concurrent.ExecutionException, org.json.JSONException, java.lang.InterruptedException {
        /*
            r21 = this;
            r0 = r21
            r7 = r22
            r8 = r23
            boolean r5 = r0.f7531a
            boolean r6 = r0.f7532b
            java.lang.String r3 = "images"
            r4 = 0
            r1 = r22
            r2 = r23
            java.util.List r1 = r1.e(r2, r3, r4, r5, r6)
            boolean r2 = r0.f7531a
            java.lang.String r3 = "app_icon"
            r4 = 1
            com.google.android.gms.internal.ads.zzanz r2 = r7.c(r8, r3, r4, r2)
            java.lang.String r3 = "video"
            com.google.android.gms.internal.ads.zzanz r3 = r7.l(r8, r3)
            com.google.android.gms.internal.ads.zzanz r4 = r22.p(r23)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r1 = r1.iterator()
        L31:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L47
            java.lang.Object r5 = r1.next()
            com.google.android.gms.internal.ads.zzanz r5 = (com.google.android.gms.internal.ads.zzanz) r5
            java.lang.Object r5 = r5.get()
            com.google.android.gms.internal.ads.zzon r5 = (com.google.android.gms.internal.ads.zzon) r5
            r7.add(r5)
            goto L31
        L47:
            com.google.android.gms.internal.ads.zzaqw r1 = com.google.android.gms.internal.ads.zzabv.m(r3)
            com.google.android.gms.internal.ads.zzoo r3 = new com.google.android.gms.internal.ads.zzoo
            java.lang.String r5 = "headline"
            java.lang.String r5 = r8.getString(r5)
            boolean r6 = r0.f7533c
            if (r6 == 0) goto La1
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r6 = com.google.android.gms.internal.ads.zznk.R4
            com.google.android.gms.internal.ads.zzni r9 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r6 = r9.c(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto La1
            com.google.android.gms.internal.ads.zzajm r6 = com.google.android.gms.ads.internal.zzbv.j()
            android.content.res.Resources r6 = r6.c()
            if (r6 == 0) goto L7a
            int r9 = com.google.android.gms.ads.impl.R.string.f4958s7
            java.lang.String r6 = r6.getString(r9)
            goto L7c
        L7a:
            java.lang.String r6 = "Test Ad"
        L7c:
            if (r5 == 0) goto La2
            java.lang.String r9 = java.lang.String.valueOf(r6)
            int r9 = r9.length()
            int r9 = r9 + 3
            int r10 = r5.length()
            int r9 = r9 + r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r10.append(r6)
            java.lang.String r6 = " : "
            r10.append(r6)
            r10.append(r5)
            java.lang.String r5 = r10.toString()
        La1:
            r6 = r5
        La2:
            java.lang.String r5 = "body"
            java.lang.String r9 = r8.getString(r5)
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.ads.zzpw r2 = (com.google.android.gms.internal.ads.zzpw) r2
            java.lang.String r5 = "call_to_action"
            java.lang.String r10 = r8.getString(r5)
            r11 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            java.lang.String r5 = "rating"
            double r11 = r8.optDouble(r5, r11)
            java.lang.String r5 = "store"
            java.lang.String r13 = r8.optString(r5)
            java.lang.String r5 = "price"
            java.lang.String r14 = r8.optString(r5)
            java.lang.Object r4 = r4.get()
            r15 = r4
            com.google.android.gms.internal.ads.zzoj r15 = (com.google.android.gms.internal.ads.zzoj) r15
            android.os.Bundle r16 = new android.os.Bundle
            r16.<init>()
            r4 = 0
            if (r1 == 0) goto Lde
            com.google.android.gms.internal.ads.zzarl r5 = r1.r0()
            r17 = r5
            goto Le0
        Lde:
            r17 = r4
        Le0:
            if (r1 == 0) goto Le9
            android.view.View r1 = r1.getView()
            r18 = r1
            goto Leb
        Le9:
            r18 = r4
        Leb:
            r19 = 0
            r20 = 0
            r5 = r3
            r8 = r9
            r9 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacn.a(com.google.android.gms.internal.ads.zzabv, org.json.JSONObject):com.google.android.gms.internal.ads.zzpb");
    }
}
