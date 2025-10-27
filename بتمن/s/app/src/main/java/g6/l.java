package g6;

/* loaded from: classes.dex */
public final class l {
    public static <T> T a(T t8) {
        t8.getClass();
        return t8;
    }

    public static <T> T b(T t8, String str) {
        if (t8 != null) {
            return t8;
        }
        throw new NullPointerException(str);
    }

    static void c(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    static void d(boolean z8, String str) {
        if (!z8) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void e(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }
}
