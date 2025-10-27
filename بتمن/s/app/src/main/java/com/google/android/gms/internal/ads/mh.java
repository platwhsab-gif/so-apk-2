package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class mh {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<zzaqw> f6915a;

    /* renamed from: b, reason: collision with root package name */
    private String f6916b;

    public mh(zzaqw zzaqwVar) {
        this.f6915a = new WeakReference<>(zzaqwVar);
    }

    public final void c(zzacm zzacmVar) {
        zzacmVar.T("/loadHtml", new nh(this, zzacmVar));
        zzacmVar.T("/showOverlay", new ph(this, zzacmVar));
        zzacmVar.T("/hideOverlay", new qh(this, zzacmVar));
        zzaqw zzaqwVar = this.f6915a.get();
        if (zzaqwVar != null) {
            zzaqwVar.T("/sendMessageToSdk", new rh(this, zzacmVar));
        }
    }
}
