package w4;

import android.os.Handler;
import android.os.Looper;
import w4.c;

/* loaded from: classes.dex */
public class g implements c.d {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f18365a = new Handler(Looper.getMainLooper());

    @Override // w4.c.d
    public void a(Runnable runnable) {
        this.f18365a.post(runnable);
    }
}
