package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;

@zzadh
/* loaded from: classes.dex */
public class zzkd extends AdListener {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9349a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private AdListener f9350b;

    @Override // com.google.android.gms.ads.AdListener
    public void f() {
        synchronized (this.f9349a) {
            AdListener adListener = this.f9350b;
            if (adListener != null) {
                adListener.f();
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void g(int i8) {
        synchronized (this.f9349a) {
            AdListener adListener = this.f9350b;
            if (adListener != null) {
                adListener.g(i8);
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void j() {
        synchronized (this.f9349a) {
            AdListener adListener = this.f9350b;
            if (adListener != null) {
                adListener.j();
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void k() {
        synchronized (this.f9349a) {
            AdListener adListener = this.f9350b;
            if (adListener != null) {
                adListener.k();
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void m() {
        synchronized (this.f9349a) {
            AdListener adListener = this.f9350b;
            if (adListener != null) {
                adListener.m();
            }
        }
    }

    public final void n(AdListener adListener) {
        synchronized (this.f9349a) {
            this.f9350b = adListener;
        }
    }
}
