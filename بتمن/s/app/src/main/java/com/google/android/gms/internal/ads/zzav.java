package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class zzav extends zzr<String> {

    /* renamed from: v, reason: collision with root package name */
    private final Object f8402v;

    /* renamed from: w, reason: collision with root package name */
    private zzz<String> f8403w;

    public zzav(int i8, String str, zzz<String> zzzVar, zzy zzyVar) {
        super(i8, str, zzyVar);
        this.f8402v = new Object();
        this.f8403w = zzzVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzr
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void q(String str) {
        zzz<String> zzzVar;
        synchronized (this.f8402v) {
            zzzVar = this.f8403w;
        }
        if (zzzVar != null) {
            zzzVar.a(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzr
    protected final zzx<String> n(zzp zzpVar) {
        String str;
        try {
            byte[] bArr = zzpVar.f9721b;
            String str2 = "ISO-8859-1";
            String str3 = zzpVar.f9722c.get("Content-Type");
            if (str3 != null) {
                String[] strArrSplit = str3.split(";");
                int i8 = 1;
                while (true) {
                    if (i8 >= strArrSplit.length) {
                        break;
                    }
                    String[] strArrSplit2 = strArrSplit[i8].trim().split("=");
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str2 = strArrSplit2[1];
                        break;
                    }
                    i8++;
                }
            }
            str = new String(bArr, str2);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzpVar.f9721b);
        }
        return zzx.a(str, zzap.a(zzpVar));
    }
}
