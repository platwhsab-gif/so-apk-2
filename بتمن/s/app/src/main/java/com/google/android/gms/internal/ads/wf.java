package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;

/* loaded from: classes.dex */
final class wf implements ValueCallback<String> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ vf f7299a;

    wf(vf vfVar) {
        this.f7299a = vfVar;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(String str) {
        vf vfVar = this.f7299a;
        vfVar.f7264k.c(vfVar.f7261h, vfVar.f7262i, str, vfVar.f7263j);
    }
}
