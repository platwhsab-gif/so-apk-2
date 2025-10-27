package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
final class w implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ x f5740g;

    w(x xVar) {
        this.f5740g = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabq zabqVar = this.f5740g.f5741a;
        zabqVar.f5813h.f(zabqVar.f5813h.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
