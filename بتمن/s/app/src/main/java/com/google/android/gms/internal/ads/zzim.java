package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzim extends zzbfc<zzim> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9203c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9204d = null;

    public zzim() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
    
        r5 = new java.lang.StringBuilder(51);
        r5.append(r3);
        r5.append(" is not a valid enum CellularNetworkType");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        throw new java.lang.IllegalArgumentException(r5.toString());
     */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzim a(com.google.android.gms.internal.ads.zzbez r7) throws java.io.IOException {
        /*
            r6 = this;
        L0:
            int r0 = r7.f()
            if (r0 == 0) goto L7b
            r1 = 8
            r2 = 2
            if (r0 == r1) goto L48
            r1 = 16
            if (r0 == r1) goto L16
            boolean r0 = super.i(r7, r0)
            if (r0 != 0) goto L0
            return r6
        L16:
            int r1 = r7.a()
            int r3 = r7.k()     // Catch: java.lang.IllegalArgumentException -> L74
            if (r3 < 0) goto L23
            if (r3 > r2) goto L23
            goto L28
        L23:
            r2 = 4
            if (r3 < r2) goto L2f
            if (r3 > r2) goto L2f
        L28:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            r6.f9204d = r2     // Catch: java.lang.IllegalArgumentException -> L74
            goto L0
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L74
            r4 = 51
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L74
            r5.<init>(r4)     // Catch: java.lang.IllegalArgumentException -> L74
            r5.append(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            java.lang.String r3 = " is not a valid enum CellularNetworkType"
            r5.append(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            java.lang.String r3 = r5.toString()     // Catch: java.lang.IllegalArgumentException -> L74
            r2.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            throw r2     // Catch: java.lang.IllegalArgumentException -> L74
        L48:
            int r1 = r7.a()
            int r3 = r7.k()     // Catch: java.lang.IllegalArgumentException -> L74
            if (r3 < 0) goto L5b
            if (r3 > r2) goto L5b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            r6.f9203c = r2     // Catch: java.lang.IllegalArgumentException -> L74
            goto L0
        L5b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L74
            r4 = 43
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L74
            r5.<init>(r4)     // Catch: java.lang.IllegalArgumentException -> L74
            r5.append(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            java.lang.String r3 = " is not a valid enum NetworkType"
            r5.append(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            java.lang.String r3 = r5.toString()     // Catch: java.lang.IllegalArgumentException -> L74
            r2.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L74
            throw r2     // Catch: java.lang.IllegalArgumentException -> L74
        L74:
            r7.u(r1)
            r6.i(r7, r0)
            goto L0
        L7b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzim.a(com.google.android.gms.internal.ads.zzbez):com.google.android.gms.internal.ads.zzim");
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9203c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        Integer num2 = this.f9204d;
        if (num2 != null) {
            zzbfaVar.w(2, num2.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9203c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        Integer num2 = this.f9204d;
        return num2 != null ? iH + zzbfa.x(2, num2.intValue()) : iH;
    }
}
