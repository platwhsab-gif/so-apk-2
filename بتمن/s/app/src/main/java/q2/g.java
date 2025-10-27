package q2;

import android.view.Surface;

/* loaded from: classes.dex */
public class g extends m1.m {

    /* renamed from: i, reason: collision with root package name */
    public final int f16015i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f16016j;

    public g(Throwable th, m1.n nVar, Surface surface) {
        super(th, nVar);
        this.f16015i = System.identityHashCode(surface);
        this.f16016j = surface == null || surface.isValid();
    }
}
