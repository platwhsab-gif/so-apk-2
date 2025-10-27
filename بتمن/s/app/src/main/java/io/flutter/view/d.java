package io.flutter.view;

import android.graphics.SurfaceTexture;

/* loaded from: classes.dex */
public interface d {

    public interface a {
        void a();
    }

    public interface b {
        void onTrimMemory(int i8);
    }

    public interface c {
        void a();

        void b(b bVar);

        SurfaceTexture c();

        long d();

        void e(a aVar);
    }

    c a();
}
