package com.bumptech.glide.util;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Executors {

    /* renamed from: a, reason: collision with root package name */
    private static final Executor f4260a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final Executor f4261b = new b();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Util.v(runnable);
        }
    }

    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    private Executors() {
    }

    public static Executor a() {
        return f4261b;
    }

    public static Executor b() {
        return f4260a;
    }
}
