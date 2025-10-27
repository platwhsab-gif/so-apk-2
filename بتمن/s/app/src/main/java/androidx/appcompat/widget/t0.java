package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class t0 extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1518c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<t0>> f1519d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f1520a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1521b;

    private t0(Context context) {
        super(context);
        if (!b1.c()) {
            this.f1520a = new v0(this, context.getResources());
            this.f1521b = null;
            return;
        }
        b1 b1Var = new b1(this, context.getResources());
        this.f1520a = b1Var;
        Resources.Theme themeNewTheme = b1Var.newTheme();
        this.f1521b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        if ((context instanceof t0) || (context.getResources() instanceof v0) || (context.getResources() instanceof b1)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || b1.c();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1518c) {
            ArrayList<WeakReference<t0>> arrayList = f1519d;
            if (arrayList == null) {
                f1519d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<t0> weakReference = f1519d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1519d.remove(size);
                    }
                }
                for (int size2 = f1519d.size() - 1; size2 >= 0; size2--) {
                    WeakReference<t0> weakReference2 = f1519d.get(size2);
                    t0 t0Var = weakReference2 != null ? weakReference2.get() : null;
                    if (t0Var != null && t0Var.getBaseContext() == context) {
                        return t0Var;
                    }
                }
            }
            t0 t0Var2 = new t0(context);
            f1519d.add(new WeakReference<>(t0Var2));
            return t0Var2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1520a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1520a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1521b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i8) {
        Resources.Theme theme = this.f1521b;
        if (theme == null) {
            super.setTheme(i8);
        } else {
            theme.applyStyle(i8, true);
        }
    }
}
