package p;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static Method f15777a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f15778b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f15779c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f15780d;

    public static void a(Drawable drawable, Resources.Theme theme) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.applyTheme(theme);
        }
    }

    public static boolean b(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    public static int c(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    public static ColorFilter d(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    public static int e(Drawable drawable) throws SecurityException {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            return drawable.getLayoutDirection();
        }
        if (i8 >= 17) {
            if (!f15780d) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                    f15779c = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e8) {
                    Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e8);
                }
                f15780d = true;
            }
            Method method = f15779c;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(drawable, new Object[0])).intValue();
                } catch (Exception e9) {
                    Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e9);
                    f15779c = null;
                }
            }
        }
        return 0;
    }

    public static void f(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        } else {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        }
    }

    public static boolean g(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.isAutoMirrored();
        }
        return false;
    }

    @Deprecated
    public static void h(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void i(Drawable drawable, boolean z8) {
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(z8);
        }
    }

    public static void j(Drawable drawable, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f8, f9);
        }
    }

    public static void k(Drawable drawable, int i8, int i9, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i8, i9, i10, i11);
        }
    }

    public static boolean l(Drawable drawable, int i8) throws SecurityException {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            return drawable.setLayoutDirection(i8);
        }
        if (i9 >= 17) {
            if (!f15778b) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                    f15777a = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e8) {
                    Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e8);
                }
                f15778b = true;
            }
            Method method = f15777a;
            if (method != null) {
                try {
                    method.invoke(drawable, Integer.valueOf(i8));
                    return true;
                } catch (Exception e9) {
                    Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e9);
                    f15777a = null;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(Drawable drawable, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i8);
        } else if (drawable instanceof b) {
            ((b) drawable).setTint(i8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void n(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof b) {
            ((b) drawable).setTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof b) {
            ((b) drawable).setTintMode(mode);
        }
    }

    public static Drawable p(Drawable drawable) {
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 23 ? drawable : i8 >= 21 ? !(drawable instanceof b) ? new e(drawable) : drawable : !(drawable instanceof b) ? new d(drawable) : drawable;
    }
}
