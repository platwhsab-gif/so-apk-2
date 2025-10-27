package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class n3 extends zzav {

    /* renamed from: x, reason: collision with root package name */
    private final /* synthetic */ byte[] f6928x;

    /* renamed from: y, reason: collision with root package name */
    private final /* synthetic */ Map f6929y;

    /* renamed from: z, reason: collision with root package name */
    private final /* synthetic */ zzamy f6930z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n3(zzalt zzaltVar, int i8, String str, zzz zzzVar, zzy zzyVar, byte[] bArr, Map map, zzamy zzamyVar) {
        super(i8, str, zzzVar, zzyVar);
        this.f6928x = bArr;
        this.f6929y = map;
        this.f6930z = zzamyVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzav
    /* renamed from: E */
    public final void q(String str) {
        this.f6930z.p(str);
        super.q(str);
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final Map<String, String> a() throws zza {
        Map<String, String> map = this.f6929y;
        return map == null ? super.a() : map;
    }

    @Override // com.google.android.gms.internal.ads.zzav, com.google.android.gms.internal.ads.zzr
    protected final /* synthetic */ void q(String str) {
        q(str);
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final byte[] x() throws zza {
        byte[] bArr = this.f6928x;
        return bArr == null ? super.x() : bArr;
    }
}
