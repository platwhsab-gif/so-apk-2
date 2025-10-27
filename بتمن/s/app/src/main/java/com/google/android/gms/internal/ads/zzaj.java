package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class zzaj implements zzm {

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f7926d = zzaf.f7672b;

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    private final zzar f7927a;

    /* renamed from: b, reason: collision with root package name */
    private final zzai f7928b;

    /* renamed from: c, reason: collision with root package name */
    private final zzak f7929c;

    public zzaj(zzai zzaiVar) {
        this(zzaiVar, new zzak(4096));
    }

    private zzaj(zzai zzaiVar, zzak zzakVar) {
        this.f7928b = zzaiVar;
        this.f7927a = zzaiVar;
        this.f7929c = zzakVar;
    }

    @Deprecated
    public zzaj(zzar zzarVar) {
        this(zzarVar, new zzak(4096));
    }

    @Deprecated
    private zzaj(zzar zzarVar, zzak zzakVar) {
        this.f7927a = zzarVar;
        this.f7928b = new s1(zzarVar);
        this.f7929c = zzakVar;
    }

    private static void b(String str, zzr<?> zzrVar, zzae zzaeVar) throws zzae {
        zzab zzabVarA = zzrVar.A();
        int iZ = zzrVar.z();
        try {
            zzabVarA.a(zzaeVar);
            zzrVar.s(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZ)));
        } catch (zzae e8) {
            zzrVar.s(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iZ)));
            throw e8;
        }
    }

    private final byte[] c(InputStream inputStream, int i8) throws IOException, zzac {
        zzau zzauVar = new zzau(this.f7929c, i8);
        try {
            if (inputStream == null) {
                throw new zzac();
            }
            byte[] bArrB = this.f7929c.b(1024);
            while (true) {
                int i9 = inputStream.read(bArrB);
                if (i9 == -1) {
                    break;
                }
                zzauVar.write(bArrB, 0, i9);
            }
            byte[] byteArray = zzauVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused) {
                zzaf.c("Error occurred when closing InputStream", new Object[0]);
            }
            this.f7929c.a(bArrB);
            zzauVar.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    zzaf.c("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.f7929c.a(null);
            zzauVar.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0193  */
    @Override // com.google.android.gms.internal.ads.zzm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.internal.ads.zzp a(com.google.android.gms.internal.ads.zzr<?> r22) throws com.google.android.gms.internal.ads.zzae {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaj.a(com.google.android.gms.internal.ads.zzr):com.google.android.gms.internal.ads.zzp");
    }
}
