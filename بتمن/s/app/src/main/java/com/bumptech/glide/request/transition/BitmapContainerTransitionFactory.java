package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {

    /* renamed from: a, reason: collision with root package name */
    private final TransitionFactory<Drawable> f4220a;

    private final class a implements Transition<R> {

        /* renamed from: a, reason: collision with root package name */
        private final Transition<Drawable> f4221a;

        a(Transition<Drawable> transition) {
            this.f4221a = transition;
        }

        @Override // com.bumptech.glide.request.transition.Transition
        public boolean a(R r8, Transition.ViewAdapter viewAdapter) {
            return this.f4221a.a(new BitmapDrawable(viewAdapter.getView().getResources(), BitmapContainerTransitionFactory.this.b(r8)), viewAdapter);
        }
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition<R> a(DataSource dataSource, boolean z8) {
        return new a(this.f4220a.a(dataSource, z8));
    }

    protected abstract Bitmap b(R r8);
}
