package x3;

import android.content.Context;
import g4.j;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f18735a;

    private b() {
    }

    public static b a() {
        if (f18735a == null) {
            synchronized (b.class) {
                if (f18735a == null) {
                    f18735a = new b();
                }
            }
        }
        return f18735a;
    }

    public static void b(Context context, String str, int i8) {
        j jVarC = y3.b.e(context).c("$#topics");
        if (jVarC == null) {
            jVarC = new j();
        }
        if (i8 == 0 && jVarC.h(str, null) == null) {
            jVarC.put(str, "1");
        } else if (i8 == 1) {
            jVarC.remove(str);
        }
        y3.b.e(context).f("$#topics", jVarC);
    }
}
