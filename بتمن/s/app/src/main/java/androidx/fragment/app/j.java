package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;

/* loaded from: classes.dex */
public abstract class j<E> extends f {

    /* renamed from: g, reason: collision with root package name */
    private final Activity f2185g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f2186h;

    /* renamed from: i, reason: collision with root package name */
    private final Handler f2187i;

    /* renamed from: j, reason: collision with root package name */
    private final int f2188j;

    /* renamed from: k, reason: collision with root package name */
    final FragmentManager f2189k;

    j(Activity activity, Context context, Handler handler, int i8) {
        this.f2189k = new m();
        this.f2185g = activity;
        this.f2186h = (Context) w.h.e(context, "context == null");
        this.f2187i = (Handler) w.h.e(handler, "handler == null");
        this.f2188j = i8;
    }

    j(d dVar) {
        this(dVar, dVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.f
    public View d(int i8) {
        return null;
    }

    @Override // androidx.fragment.app.f
    public boolean e() {
        return true;
    }

    Activity g() {
        return this.f2185g;
    }

    Context h() {
        return this.f2186h;
    }

    Handler i() {
        return this.f2187i;
    }

    public abstract E j();

    public LayoutInflater k() {
        return LayoutInflater.from(this.f2186h);
    }

    public boolean l(Fragment fragment) {
        return true;
    }

    public void m(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (i8 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.a.l(this.f2186h, intent, bundle);
    }

    public void n() {
    }
}
