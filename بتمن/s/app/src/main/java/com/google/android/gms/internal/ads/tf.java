package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
final class tf implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ sf f7166g;

    tf(sf sfVar) {
        this.f7166g = sfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7166g.f7117i) {
            if (this.f7166g.f7118j && this.f7166g.f7119k) {
                sf.g(this.f7166g, false);
                zzane.f("App went background");
                Iterator it = this.f7166g.f7120l.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzgj) it.next()).a(false);
                    } catch (Exception e8) {
                        zzane.d("", e8);
                    }
                }
            } else {
                zzane.f("App is still foreground");
            }
        }
    }
}
