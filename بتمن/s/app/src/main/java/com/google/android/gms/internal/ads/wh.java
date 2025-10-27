package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.doubleclick.PublisherAdView;

/* loaded from: classes.dex */
final class wh implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ PublisherAdView f7300g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzks f7301h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzsb f7302i;

    wh(zzsb zzsbVar, PublisherAdView publisherAdView, zzks zzksVar) {
        this.f7302i = zzsbVar;
        this.f7300g = publisherAdView;
        this.f7301h = zzksVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7300g.a(this.f7301h)) {
            this.f7302i.f9817g.a(this.f7300g);
        } else {
            zzane.i("Could not bind.");
        }
    }
}
