package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.f;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* loaded from: classes.dex */
abstract class c<T extends f> {

    /* renamed from: a, reason: collision with root package name */
    private final Queue<T> f3528a = Util.f(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f3528a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t8) {
        if (this.f3528a.size() < 20) {
            this.f3528a.offer(t8);
        }
    }
}
