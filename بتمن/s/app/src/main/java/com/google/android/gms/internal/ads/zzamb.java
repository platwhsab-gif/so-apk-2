package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
public final class zzamb extends zzr<zzp> {

    /* renamed from: v, reason: collision with root package name */
    private final zzaoj<zzp> f8105v;

    /* renamed from: w, reason: collision with root package name */
    private final Map<String, String> f8106w;

    /* renamed from: x, reason: collision with root package name */
    private final zzamy f8107x;

    public zzamb(String str, zzaoj<zzp> zzaojVar) {
        this(str, null, zzaojVar);
    }

    private zzamb(String str, Map<String, String> map, zzaoj<zzp> zzaojVar) {
        super(0, str, new p3(zzaojVar));
        this.f8106w = null;
        this.f8105v = zzaojVar;
        zzamy zzamyVar = new zzamy();
        this.f8107x = zzamyVar;
        zzamyVar.f(str, "GET", null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzr
    protected final zzx<zzp> n(zzp zzpVar) {
        return zzx.a(zzpVar, zzap.a(zzpVar));
    }

    @Override // com.google.android.gms.internal.ads.zzr
    protected final /* synthetic */ void q(zzp zzpVar) {
        zzp zzpVar2 = zzpVar;
        this.f8107x.j(zzpVar2.f9722c, zzpVar2.f9720a);
        zzamy zzamyVar = this.f8107x;
        byte[] bArr = zzpVar2.f9721b;
        if (zzamy.a() && bArr != null) {
            zzamyVar.s(bArr);
        }
        this.f8105v.b(zzpVar2);
    }
}
