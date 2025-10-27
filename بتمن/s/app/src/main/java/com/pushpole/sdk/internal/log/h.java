package com.pushpole.sdk.internal.log;

import android.content.Context;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static volatile h f10934a;

    private static h a() {
        if (f10934a == null) {
            synchronized (h.class) {
                if (f10934a == null) {
                    f10934a = new h();
                }
            }
        }
        return f10934a;
    }

    public static void b(Context context, String str) {
        a();
        d(context, str);
    }

    public static int c(Context context, String str) {
        a();
        return e(context, str);
    }

    private static void d(Context context, String str) {
        y3.b.e(context).i(str, e(context, str) + 1);
    }

    private static int e(Context context, String str) {
        return y3.b.e(context).a(str, 0);
    }
}
