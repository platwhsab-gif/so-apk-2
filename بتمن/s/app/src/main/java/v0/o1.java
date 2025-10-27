package v0;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f17495a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    private static String f17496b = "goog.exo.core";

    public static synchronized void a(String str) {
        if (f17495a.add(str)) {
            f17496b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f17496b;
    }
}
