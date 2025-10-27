package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzbfi {

    /* renamed from: a, reason: collision with root package name */
    protected volatile int f8641a = -1;

    public static final <T extends zzbfi> T b(T t8, byte[] bArr) throws zzbfh {
        return (T) c(t8, bArr, 0, bArr.length);
    }

    private static final <T extends zzbfi> T c(T t8, byte[] bArr, int i8, int i9) throws zzbfh {
        try {
            zzbez zzbezVarV = zzbez.v(bArr, 0, i9);
            t8.a(zzbezVarV);
            zzbezVarV.p(0);
            return t8;
        } catch (zzbfh e8) {
            throw e8;
        } catch (IOException e9) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e9);
        }
    }

    public static final byte[] g(zzbfi zzbfiVar) {
        int iE = zzbfiVar.e();
        byte[] bArr = new byte[iE];
        try {
            zzbfa zzbfaVarU = zzbfa.u(bArr, 0, iE);
            zzbfiVar.d(zzbfaVarU);
            zzbfaVarU.f();
            return bArr;
        } catch (IOException e8) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e8);
        }
    }

    public abstract zzbfi a(zzbez zzbezVar) throws IOException;

    public void d(zzbfa zzbfaVar) throws IOException {
    }

    public final int e() {
        int iH = h();
        this.f8641a = iH;
        return iH;
    }

    @Override // 
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public zzbfi clone() throws CloneNotSupportedException {
        return (zzbfi) super.clone();
    }

    protected int h() {
        return 0;
    }

    public String toString() {
        return zzbfj.b(this);
    }
}
