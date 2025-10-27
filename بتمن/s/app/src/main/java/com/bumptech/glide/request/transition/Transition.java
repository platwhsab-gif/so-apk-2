package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes.dex */
public interface Transition<R> {

    public interface ViewAdapter {
        void d(Drawable drawable);

        Drawable f();

        View getView();
    }

    boolean a(R r8, ViewAdapter viewAdapter);
}
