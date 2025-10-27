package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
final class p implements zzank<List<zzon>, zzoj> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f6975a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Integer f6976b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Integer f6977c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ int f6978d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ int f6979e;

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ int f6980f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ int f6981g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ boolean f6982h;

    p(zzabv zzabvVar, String str, Integer num, Integer num2, int i8, int i9, int i10, int i11, boolean z8) {
        this.f6975a = str;
        this.f6976b = num;
        this.f6977c = num2;
        this.f6978d = i8;
        this.f6979e = i9;
        this.f6980f = i10;
        this.f6981g = i11;
        this.f6982h = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzank
    public final /* synthetic */ zzoj apply(List<zzon> list) {
        List<zzon> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        String str = this.f6975a;
        Integer num = this.f6976b;
        Integer num2 = this.f6977c;
        int i8 = this.f6978d;
        return new zzoj(str, list2, num, num2, i8 > 0 ? Integer.valueOf(i8) : null, this.f6979e + this.f6980f, this.f6981g, this.f6982h);
    }
}
