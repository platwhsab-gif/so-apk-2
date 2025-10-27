package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzami extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    private final zzanf f8115d;

    /* renamed from: e, reason: collision with root package name */
    private final String f8116e;

    public zzami(Context context, String str, String str2) {
        this(str2, zzbv.f().e0(context, str));
    }

    private zzami(String str, String str2) {
        this.f8115d = new zzanf(str2);
        this.f8116e = str;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        this.f8115d.a(this.f8116e);
    }
}
