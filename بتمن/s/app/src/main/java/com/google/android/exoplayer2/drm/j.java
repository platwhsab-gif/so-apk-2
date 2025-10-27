package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.k;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface j {

    public static class a extends IOException {

        /* renamed from: g, reason: collision with root package name */
        public final int f4520g;

        public a(Throwable th, int i8) {
            super(th);
            this.f4520g = i8;
        }
    }

    void a(k.a aVar);

    void b(k.a aVar);

    UUID c();

    boolean d();

    Map<String, String> e();

    boolean f(String str);

    a g();

    int getState();

    y0.b h();
}
