package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class ViewTransition<R> implements Transition<R> {

    /* renamed from: a, reason: collision with root package name */
    private final a f4236a;

    interface a {
        Animation a(Context context);
    }

    ViewTransition(a aVar) {
        this.f4236a = aVar;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(R r8, Transition.ViewAdapter viewAdapter) {
        View view = viewAdapter.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.f4236a.a(view.getContext()));
        return false;
    }
}
