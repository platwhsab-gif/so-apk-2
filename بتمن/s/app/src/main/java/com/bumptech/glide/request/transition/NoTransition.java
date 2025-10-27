package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class NoTransition<R> implements Transition<R> {

    /* renamed from: a, reason: collision with root package name */
    static final NoTransition<?> f4229a = new NoTransition<>();

    /* renamed from: b, reason: collision with root package name */
    private static final TransitionFactory<?> f4230b = new NoAnimationFactory();

    public static class NoAnimationFactory<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.transition.TransitionFactory
        public Transition<R> a(DataSource dataSource, boolean z8) {
            return NoTransition.f4229a;
        }
    }

    public static <R> Transition<R> b() {
        return f4229a;
    }

    public static <R> TransitionFactory<R> c() {
        return (TransitionFactory<R>) f4230b;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(Object obj, Transition.ViewAdapter viewAdapter) {
        return false;
    }
}
