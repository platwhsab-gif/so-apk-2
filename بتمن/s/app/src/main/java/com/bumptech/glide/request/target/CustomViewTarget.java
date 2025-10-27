package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.R;
import com.bumptech.glide.request.Request;

/* loaded from: classes.dex */
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {

    /* renamed from: j, reason: collision with root package name */
    private static final int f4183j = R.id.glide_custom_view_target_tag;

    /* renamed from: g, reason: collision with root package name */
    protected final T f4184g;

    /* renamed from: h, reason: collision with root package name */
    private View.OnAttachStateChangeListener f4185h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4186i;

    private Object d() {
        return this.f4184g.getTag(f4183j);
    }

    private void f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f4185h;
        if (onAttachStateChangeListener == null || this.f4186i) {
            return;
        }
        this.f4184g.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f4186i = true;
    }

    private void l(Object obj) {
        this.f4184g.setTag(f4183j, obj);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void Q() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void a(SizeReadyCallback sizeReadyCallback) {
        throw null;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void c(Request request) {
        l(request);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void g(Drawable drawable) {
        f();
        h(drawable);
    }

    protected void h(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request i() {
        Object objD = d();
        if (objD == null) {
            return null;
        }
        if (objD instanceof Request) {
            return (Request) objD;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void j(Drawable drawable) {
        throw null;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void k(SizeReadyCallback sizeReadyCallback) {
        throw null;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    public String toString() {
        return "Target for: " + this.f4184g;
    }
}
