package com.google.android.gms.internal.ads;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class p9 extends WeakReference<Throwable> {

    /* renamed from: a, reason: collision with root package name */
    private final int f6994a;

    public p9(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, null);
        if (th == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.f6994a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == p9.class) {
            if (this == obj) {
                return true;
            }
            p9 p9Var = (p9) obj;
            if (this.f6994a == p9Var.f6994a && get() == p9Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6994a;
    }
}
