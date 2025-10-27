package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzaix implements zzft {

    /* renamed from: g, reason: collision with root package name */
    private final Context f7914g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f7915h;

    /* renamed from: i, reason: collision with root package name */
    private String f7916i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7917j;

    public zzaix(Context context, String str) {
        this.f7914g = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f7916i = str;
        this.f7917j = false;
        this.f7915h = new Object();
    }

    public final void a(String str) {
        this.f7916i = str;
    }

    @Override // com.google.android.gms.internal.ads.zzft
    public final void b(zzfs zzfsVar) {
        c(zzfsVar.f9049m);
    }

    public final void c(boolean z8) {
        if (zzbv.C().v(this.f7914g)) {
            synchronized (this.f7915h) {
                if (this.f7917j == z8) {
                    return;
                }
                this.f7917j = z8;
                if (TextUtils.isEmpty(this.f7916i)) {
                    return;
                }
                if (this.f7917j) {
                    zzbv.C().l(this.f7914g, this.f7916i);
                } else {
                    zzbv.C().n(this.f7914g, this.f7916i);
                }
            }
        }
    }
}
