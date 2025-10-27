package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbfc;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzbfc<M extends zzbfc<M>> extends zzbfi {

    /* renamed from: b, reason: collision with root package name */
    protected zzbfe f8631b;

    @Override // com.google.android.gms.internal.ads.zzbfi
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzbfc zzbfcVar = (zzbfc) super.clone();
        zzbfg.a(this, zzbfcVar);
        return zzbfcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public void d(zzbfa zzbfaVar) throws IOException {
        if (this.f8631b == null) {
            return;
        }
        for (int i8 = 0; i8 < this.f8631b.d(); i8++) {
            this.f8631b.h(i8).d(zzbfaVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: f */
    public final /* synthetic */ zzbfi clone() throws CloneNotSupportedException {
        return (zzbfc) clone();
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    protected int h() {
        if (this.f8631b == null) {
            return 0;
        }
        int iH = 0;
        for (int i8 = 0; i8 < this.f8631b.d(); i8++) {
            iH += this.f8631b.h(i8).h();
        }
        return iH;
    }

    protected final boolean i(zzbez zzbezVar, int i8) throws IOException {
        int iA = zzbezVar.a();
        if (!zzbezVar.q(i8)) {
            return false;
        }
        int i9 = i8 >>> 3;
        jd jdVar = new jd(i8, zzbezVar.e(iA, zzbezVar.a() - iA));
        id idVarG = null;
        zzbfe zzbfeVar = this.f8631b;
        if (zzbfeVar == null) {
            this.f8631b = new zzbfe();
        } else {
            idVarG = zzbfeVar.g(i9);
        }
        if (idVarG == null) {
            idVarG = new id();
            this.f8631b.f(i9, idVarG);
        }
        idVarG.f(jdVar);
        return true;
    }
}
