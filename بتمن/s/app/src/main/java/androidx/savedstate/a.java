package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f2636a;

    /* renamed from: b, reason: collision with root package name */
    private final SavedStateRegistry f2637b = new SavedStateRegistry();

    private a(b bVar) {
        this.f2636a = bVar;
    }

    public static a a(b bVar) {
        return new a(bVar);
    }

    public SavedStateRegistry b() {
        return this.f2637b;
    }

    public void c(Bundle bundle) {
        Lifecycle lifecycle = this.f2636a.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.addObserver(new Recreator(this.f2636a));
        this.f2637b.b(lifecycle, bundle);
    }

    public void d(Bundle bundle) {
        this.f2637b.c(bundle);
    }
}
