package com.google.android.gms.internal.firebase_messaging;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class e extends WeakReference<Throwable> {

    /* renamed from: a, reason: collision with root package name */
    private final int f10117a;

    public e(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.f10117a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == e.class) {
            if (this == obj) {
                return true;
            }
            e eVar = (e) obj;
            if (this.f10117a == eVar.f10117a && get() == eVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10117a;
    }
}
