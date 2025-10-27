package h3;

import f3.d;
import java.lang.reflect.AccessibleObject;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final b f11960a;

    static {
        f11960a = d.c() < 9 ? new a() : new c();
    }

    public static b a() {
        return f11960a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
