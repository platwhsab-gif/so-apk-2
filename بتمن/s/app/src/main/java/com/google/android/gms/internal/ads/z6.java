package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
final class z6 {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f7396a = {"UNKNOWN", "HOST_LOOKUP", "UNSUPPORTED_AUTH_SCHEME", "AUTHENTICATION", "PROXY_AUTHENTICATION", "CONNECT", "IO", "TIMEOUT", "REDIRECT_LOOP", "UNSUPPORTED_SCHEME", "FAILED_SSL_HANDSHAKE", "BAD_URL", "FILE", "FILE_NOT_FOUND", "TOO_MANY_REQUESTS"};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f7397b = {"NOT_YET_VALID", "EXPIRED", "ID_MISMATCH", "UNTRUSTED", "DATE_INVALID", "INVALID"};

    z6() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /*
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zznk.Y1
            com.google.android.gms.internal.ads.zzni r1 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r0 = r1.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L13
            return
        L13:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "err"
            r0.putString(r1, r2)
            java.lang.String r2 = "code"
            r0.putString(r2, r3)
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L37
            android.net.Uri r2 = android.net.Uri.parse(r4)
            java.lang.String r3 = r2.getHost()
            if (r3 == 0) goto L37
            java.lang.String r2 = r2.getHost()
            goto L39
        L37:
            java.lang.String r2 = ""
        L39:
            java.lang.String r3 = "host"
            r0.putString(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.z6.b(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a(android.net.http.SslError r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            int r0 = r4.getPrimaryError()
            if (r0 < 0) goto L11
            java.lang.String[] r1 = com.google.android.gms.internal.ads.z6.f7397b
            int r2 = r1.length
            if (r0 >= r2) goto L11
            r0 = r1[r0]
            goto L15
        L11:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L15:
            java.lang.String r4 = r4.getUrl()
            java.lang.String r1 = "ssl_err"
            b(r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.z6.a(android.net.http.SslError):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void c(int r4, java.lang.String r5) {
        /*
            r3 = this;
            if (r4 >= 0) goto Ld
            int r0 = -r4
            int r0 = r0 + (-1)
            java.lang.String[] r1 = com.google.android.gms.internal.ads.z6.f7396a
            int r2 = r1.length
            if (r0 >= r2) goto Ld
            r4 = r1[r0]
            goto L11
        Ld:
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L11:
            java.lang.String r0 = "http_err"
            b(r0, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.z6.c(int, java.lang.String):void");
    }
}
