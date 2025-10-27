package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.BackgroundDetector;

/* loaded from: classes.dex */
final class t implements BackgroundDetector.BackgroundStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleApiManager f5733a;

    t(GoogleApiManager googleApiManager) {
        this.f5733a = googleApiManager;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void a(boolean z8) {
        GoogleApiManager googleApiManager = this.f5733a;
        googleApiManager.f5616v.sendMessage(googleApiManager.f5616v.obtainMessage(1, Boolean.valueOf(z8)));
    }
}
