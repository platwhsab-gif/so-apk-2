package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public interface Target<R> extends LifecycleListener {
    void a(SizeReadyCallback sizeReadyCallback);

    void b(R r8, Transition<? super R> transition);

    void c(Request request);

    void e(Drawable drawable);

    void g(Drawable drawable);

    Request i();

    void j(Drawable drawable);

    void k(SizeReadyCallback sizeReadyCallback);
}
