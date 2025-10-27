package androidx.transition;

import android.os.IBinder;

/* loaded from: classes.dex */
class h0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f2718a;

    h0(IBinder iBinder) {
        this.f2718a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof h0) && ((h0) obj).f2718a.equals(this.f2718a);
    }

    public int hashCode() {
        return this.f2718a.hashCode();
    }
}
