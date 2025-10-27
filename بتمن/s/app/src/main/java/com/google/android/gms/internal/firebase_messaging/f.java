package com.google.android.gms.internal.firebase_messaging;

/* loaded from: classes.dex */
final class f extends c {

    /* renamed from: b, reason: collision with root package name */
    private final d f10118b = new d();

    f() {
    }

    @Override // com.google.android.gms.internal.firebase_messaging.c
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.f10118b.a(th, true).add(th2);
    }
}
