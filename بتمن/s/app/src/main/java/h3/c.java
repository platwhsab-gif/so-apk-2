package h3;

import com.google.gson.m;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    private static Class f11961d;

    /* renamed from: b, reason: collision with root package name */
    private final Object f11962b = d();

    /* renamed from: c, reason: collision with root package name */
    private final Field f11963c = c();

    c() {
    }

    private static Field c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private static Object d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f11961d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // h3.b
    public void b(AccessibleObject accessibleObject) {
        if (e(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e8) {
            throw new m("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e8);
        }
    }

    boolean e(AccessibleObject accessibleObject) {
        if (this.f11962b != null && this.f11963c != null) {
            try {
                f11961d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f11962b, accessibleObject, Long.valueOf(((Long) f11961d.getMethod("objectFieldOffset", Field.class).invoke(this.f11962b, this.f11963c)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
