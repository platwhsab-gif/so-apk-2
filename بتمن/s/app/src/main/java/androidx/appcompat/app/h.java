package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private static Field f832a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f833b;

    /* renamed from: c, reason: collision with root package name */
    private static Class<?> f834c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f835d;

    /* renamed from: e, reason: collision with root package name */
    private static Field f836e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f837f;

    /* renamed from: g, reason: collision with root package name */
    private static Field f838g;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f839h;

    static void a(Resources resources) throws IllegalArgumentException {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return;
        }
        if (i8 >= 24) {
            d(resources);
        } else if (i8 >= 23) {
            c(resources);
        } else if (i8 >= 21) {
            b(resources);
        }
    }

    private static void b(Resources resources) {
        if (!f833b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f832a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e8);
            }
            f833b = true;
        }
        Field field = f832a;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e9) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e9);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    private static void c(Resources resources) throws IllegalArgumentException {
        if (!f833b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f832a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e8);
            }
            f833b = true;
        }
        Object obj = null;
        Field field = f832a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e9) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e9);
            }
        }
        if (obj == null) {
            return;
        }
        e(obj);
    }

    private static void d(Resources resources) throws IllegalArgumentException {
        Object obj;
        if (!f839h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f838g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e8);
            }
            f839h = true;
        }
        Field field = f838g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e9) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e9);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f833b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f832a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e10);
            }
            f833b = true;
        }
        Field field2 = f832a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e11);
            }
        }
        if (obj2 != null) {
            e(obj2);
        }
    }

    private static void e(Object obj) {
        if (!f835d) {
            try {
                f834c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e8) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e8);
            }
            f835d = true;
        }
        Class<?> cls = f834c;
        if (cls == null) {
            return;
        }
        if (!f837f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f836e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e9);
            }
            f837f = true;
        }
        Field field = f836e;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e10) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e10);
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
