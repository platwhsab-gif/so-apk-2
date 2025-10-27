package com.google.android.gms.internal.ads;

import android.content.Context;

@zzadh
/* loaded from: classes.dex */
public class zzabn extends zzabf {
    zzabn(Context context, zzaji zzajiVar, zzaqw zzaqwVar, zzabm zzabmVar) {
        super(context, zzajiVar, zzaqwVar, zzabmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    protected final void c() {
        if (this.f7474e.f7642l != -2) {
            return;
        }
        this.f7472c.y4().w(this);
        f();
        zzane.f("Loading HTML in WebView.");
        zzaqw zzaqwVar = this.f7472c;
        zzaej zzaejVar = this.f7474e;
        zzaqwVar.l5(zzaejVar.f7639i, zzaejVar.f7640j, null);
    }

    protected void f() {
    }
}
