package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewTransition;

/* loaded from: classes.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a, reason: collision with root package name */
    private final ViewTransition.a f4231a;

    /* renamed from: b, reason: collision with root package name */
    private Transition<R> f4232b;

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition<R> a(DataSource dataSource, boolean z8) {
        if (dataSource == DataSource.MEMORY_CACHE || !z8) {
            return NoTransition.b();
        }
        if (this.f4232b == null) {
            this.f4232b = new ViewTransition(this.f4231a);
        }
        return this.f4232b;
    }
}
