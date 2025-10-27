package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {

    /* renamed from: a, reason: collision with root package name */
    private final int f4227a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4228b;

    public DrawableCrossFadeTransition(int i8, boolean z8) {
        this.f4227a = i8;
        this.f4228b = z8;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, Transition.ViewAdapter viewAdapter) {
        Drawable drawableF = viewAdapter.f();
        if (drawableF == null) {
            drawableF = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableF, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f4228b);
        transitionDrawable.startTransition(this.f4227a);
        viewAdapter.d(transitionDrawable);
        return true;
    }
}
