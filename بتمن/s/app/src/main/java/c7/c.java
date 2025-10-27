package c7;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import k6.l;
import k6.m;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3187a;
    private static volatile Choreographer choreographer;

    static {
        Object objA;
        try {
            l.a aVar = l.f14028g;
            objA = l.a(new a(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            l.a aVar2 = l.f14028g;
            objA = l.a(m.a(th));
        }
        f3187a = (b) (l.c(objA) ? null : objA);
    }

    public static final Handler a(Looper looper, boolean z8) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i8;
        if (!z8 || (i8 = Build.VERSION.SDK_INT) < 16) {
            return new Handler(looper);
        }
        if (i8 < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }
}
