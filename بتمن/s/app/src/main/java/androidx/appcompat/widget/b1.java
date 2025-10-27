package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class b1 extends Resources {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1301b = false;

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f1302a;

    public b1(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1302a = new WeakReference<>(context);
    }

    public static boolean a() {
        return f1301b;
    }

    public static void b(boolean z8) {
        f1301b = z8;
    }

    public static boolean c() {
        return a() && Build.VERSION.SDK_INT <= 20;
    }

    final Drawable d(int i8) {
        return super.getDrawable(i8);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i8) throws Resources.NotFoundException {
        Context context = this.f1302a.get();
        return context != null ? m0.h().t(context, this, i8) : super.getDrawable(i8);
    }
}
