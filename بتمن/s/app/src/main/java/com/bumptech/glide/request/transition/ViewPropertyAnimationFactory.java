package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewPropertyTransition;

/* loaded from: classes.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a, reason: collision with root package name */
    private final ViewPropertyTransition.Animator f4233a;

    /* renamed from: b, reason: collision with root package name */
    private ViewPropertyTransition<R> f4234b;

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition<R> a(DataSource dataSource, boolean z8) {
        if (dataSource == DataSource.MEMORY_CACHE || !z8) {
            return NoTransition.b();
        }
        if (this.f4234b == null) {
            this.f4234b = new ViewPropertyTransition<>(this.f4233a);
        }
        return this.f4234b;
    }
}
