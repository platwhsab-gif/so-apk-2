package e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.m0;
import java.util.WeakHashMap;
import n.c;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f11224a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<Context, SparseArray<C0102a>> f11225b = new WeakHashMap<>(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11226c = new Object();

    /* renamed from: e.a$a, reason: collision with other inner class name */
    private static class C0102a {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f11227a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f11228b;

        C0102a(ColorStateList colorStateList, Configuration configuration) {
            this.f11227a = colorStateList;
            this.f11228b = configuration;
        }
    }

    private static void a(Context context, int i8, ColorStateList colorStateList) {
        synchronized (f11226c) {
            WeakHashMap<Context, SparseArray<C0102a>> weakHashMap = f11225b;
            SparseArray<C0102a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i8, new C0102a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    private static ColorStateList b(Context context, int i8) {
        C0102a c0102a;
        synchronized (f11226c) {
            SparseArray<C0102a> sparseArray = f11225b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0102a = sparseArray.get(i8)) != null) {
                if (c0102a.f11228b.equals(context.getResources().getConfiguration())) {
                    return c0102a.f11227a;
                }
                sparseArray.remove(i8);
            }
            return null;
        }
    }

    public static ColorStateList c(Context context, int i8) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i8);
        }
        ColorStateList colorStateListB = b(context, i8);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListF = f(context, i8);
        if (colorStateListF == null) {
            return androidx.core.content.a.d(context, i8);
        }
        a(context, i8, colorStateListF);
        return colorStateListF;
    }

    public static Drawable d(Context context, int i8) {
        return m0.h().j(context, i8);
    }

    private static TypedValue e() {
        ThreadLocal<TypedValue> threadLocal = f11224a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList f(Context context, int i8) throws Resources.NotFoundException {
        if (g(context, i8)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return c.a(resources, resources.getXml(i8), context.getTheme());
        } catch (Exception e8) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e8);
            return null;
        }
    }

    private static boolean g(Context context, int i8) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        TypedValue typedValueE = e();
        resources.getValue(i8, typedValueE, true);
        int i9 = typedValueE.type;
        return i9 >= 28 && i9 <= 31;
    }
}
