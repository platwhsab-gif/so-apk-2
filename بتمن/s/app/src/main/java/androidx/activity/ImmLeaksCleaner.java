package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* renamed from: h, reason: collision with root package name */
    private static int f615h;

    /* renamed from: i, reason: collision with root package name */
    private static Field f616i;

    /* renamed from: j, reason: collision with root package name */
    private static Field f617j;

    /* renamed from: k, reason: collision with root package name */
    private static Field f618k;

    /* renamed from: g, reason: collision with root package name */
    private Activity f619g;

    ImmLeaksCleaner(Activity activity) {
        this.f619g = activity;
    }

    private static void a() {
        try {
            f615h = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f617j = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f618k = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f616i = declaredField3;
            declaredField3.setAccessible(true);
            f615h = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws IllegalArgumentException {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f615h == 0) {
            a();
        }
        if (f615h == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f619g.getSystemService("input_method");
            try {
                Object obj = f616i.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f617j.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f618k.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (ClassCastException unused2) {
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
