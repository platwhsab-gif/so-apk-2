package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzil extends zzbfc<zzil> {

    /* renamed from: c, reason: collision with root package name */
    private zzij f9199c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzir[] f9200d = zzir.j();

    /* renamed from: e, reason: collision with root package name */
    private Integer f9201e = null;

    /* renamed from: f, reason: collision with root package name */
    private zzis f9202f = null;

    public zzil() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzil a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                if (this.f9199c == null) {
                    this.f9199c = new zzij();
                }
                zzbfiVar = this.f9199c;
            } else if (iF == 18) {
                int iA = zzbfl.a(zzbezVar, 18);
                zzir[] zzirVarArr = this.f9200d;
                int length = zzirVarArr == null ? 0 : zzirVarArr.length;
                int i8 = iA + length;
                zzir[] zzirVarArr2 = new zzir[i8];
                if (length != 0) {
                    System.arraycopy(zzirVarArr, 0, zzirVarArr2, 0, length);
                }
                while (length < i8 - 1) {
                    zzirVarArr2[length] = new zzir();
                    zzbezVar.d(zzirVarArr2[length]);
                    zzbezVar.f();
                    length++;
                }
                zzirVarArr2[length] = new zzir();
                zzbezVar.d(zzirVarArr2[length]);
                this.f9200d = zzirVarArr2;
            } else if (iF == 24) {
                int iA2 = zzbezVar.a();
                try {
                    this.f9201e = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA2);
                    i(zzbezVar, iF);
                }
            } else if (iF == 34) {
                if (this.f9202f == null) {
                    this.f9202f = new zzis();
                }
                zzbfiVar = this.f9202f;
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
            zzbezVar.d(zzbfiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zzij zzijVar = this.f9199c;
        if (zzijVar != null) {
            zzbfaVar.c(1, zzijVar);
        }
        zzir[] zzirVarArr = this.f9200d;
        if (zzirVarArr != null && zzirVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzir[] zzirVarArr2 = this.f9200d;
                if (i8 >= zzirVarArr2.length) {
                    break;
                }
                zzir zzirVar = zzirVarArr2[i8];
                if (zzirVar != null) {
                    zzbfaVar.c(2, zzirVar);
                }
                i8++;
            }
        }
        Integer num = this.f9201e;
        if (num != null) {
            zzbfaVar.w(3, num.intValue());
        }
        zzis zzisVar = this.f9202f;
        if (zzisVar != null) {
            zzbfaVar.c(4, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        zzij zzijVar = this.f9199c;
        if (zzijVar != null) {
            iH += zzbfa.g(1, zzijVar);
        }
        zzir[] zzirVarArr = this.f9200d;
        if (zzirVarArr != null && zzirVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzir[] zzirVarArr2 = this.f9200d;
                if (i8 >= zzirVarArr2.length) {
                    break;
                }
                zzir zzirVar = zzirVarArr2[i8];
                if (zzirVar != null) {
                    iH += zzbfa.g(2, zzirVar);
                }
                i8++;
            }
        }
        Integer num = this.f9201e;
        if (num != null) {
            iH += zzbfa.x(3, num.intValue());
        }
        zzis zzisVar = this.f9202f;
        return zzisVar != null ? iH + zzbfa.g(4, zzisVar) : iH;
    }
}
