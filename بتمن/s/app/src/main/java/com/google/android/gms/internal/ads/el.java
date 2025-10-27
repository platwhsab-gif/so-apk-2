package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class el implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzxe f6603g;

    el(zzxk zzxkVar, zzxe zzxeVar) {
        this.f6603g = zzxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6603g.f9967c.destroy();
        } catch (RemoteException e8) {
            zzane.e("Could not destroy mediation adapter.", e8);
        }
    }
}
