package kotlin.jvm.internal;

import u6.o;
import u6.p;
import u6.q;
import u6.r;
import u6.s;
import u6.t;
import u6.u;
import u6.v;
import u6.w;

/* loaded from: classes.dex */
public class n {
    public static Object a(Object obj, int i8) {
        if (obj != null && !c(obj, i8)) {
            f(obj, "kotlin.jvm.functions.Function" + i8);
        }
        return obj;
    }

    public static int b(Object obj) {
        if (obj instanceof f) {
            return ((f) obj).getArity();
        }
        if (obj instanceof u6.a) {
            return 0;
        }
        if (obj instanceof u6.l) {
            return 1;
        }
        if (obj instanceof p) {
            return 2;
        }
        if (obj instanceof q) {
            return 3;
        }
        if (obj instanceof r) {
            return 4;
        }
        if (obj instanceof s) {
            return 5;
        }
        if (obj instanceof t) {
            return 6;
        }
        if (obj instanceof u) {
            return 7;
        }
        if (obj instanceof v) {
            return 8;
        }
        if (obj instanceof w) {
            return 9;
        }
        if (obj instanceof u6.b) {
            return 10;
        }
        if (obj instanceof u6.c) {
            return 11;
        }
        if (obj instanceof u6.d) {
            return 12;
        }
        if (obj instanceof u6.e) {
            return 13;
        }
        if (obj instanceof u6.f) {
            return 14;
        }
        if (obj instanceof u6.g) {
            return 15;
        }
        if (obj instanceof u6.h) {
            return 16;
        }
        if (obj instanceof u6.i) {
            return 17;
        }
        if (obj instanceof u6.j) {
            return 18;
        }
        if (obj instanceof u6.k) {
            return 19;
        }
        if (obj instanceof u6.m) {
            return 20;
        }
        if (obj instanceof u6.n) {
            return 21;
        }
        return obj instanceof o ? 22 : -1;
    }

    public static boolean c(Object obj, int i8) {
        return (obj instanceof k6.c) && b(obj) == i8;
    }

    private static <T extends Throwable> T d(T t8) {
        return (T) i.j(t8, n.class.getName());
    }

    public static ClassCastException e(ClassCastException classCastException) {
        throw ((ClassCastException) d(classCastException));
    }

    public static void f(Object obj, String str) {
        g((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void g(String str) {
        throw e(new ClassCastException(str));
    }
}
