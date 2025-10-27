package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* renamed from: a, reason: collision with root package name */
    private final int f4223a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4224b;

    /* renamed from: c, reason: collision with root package name */
    private DrawableCrossFadeTransition f4225c;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final int f4226a;

        public Builder() {
            this(300);
        }

        public Builder(int i8) {
            this.f4226a = i8;
        }
    }

    private Transition<Drawable> b() {
        if (this.f4225c == null) {
            this.f4225c = new DrawableCrossFadeTransition(this.f4223a, this.f4224b);
        }
        return this.f4225c;
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition<Drawable> a(DataSource dataSource, boolean z8) {
        return dataSource == DataSource.MEMORY_CACHE ? NoTransition.b() : b();
    }
}
