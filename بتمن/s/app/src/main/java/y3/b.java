package y3;

import android.content.Context;
import android.content.SharedPreferences;
import g4.j;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static volatile b f19122b;

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f19123a;

    private b(Context context) {
        this.f19123a = context.getSharedPreferences("com.pushpole.sdk.keystore", 0);
    }

    public static b e(Context context) {
        if (f19122b == null) {
            synchronized (b.class) {
                if (f19122b == null) {
                    f19122b = new b(context);
                }
            }
        }
        return f19122b;
    }

    public final int a(String str, int i8) {
        return this.f19123a.getInt(str, i8);
    }

    public final synchronized long b(String str, long j8) {
        return this.f19123a.getLong(str, j8);
    }

    public final j c(String str) {
        String strD = d(str, null);
        if (strD == null) {
            return null;
        }
        try {
            return j.d(strD);
        } catch (g4.a unused) {
            return null;
        }
    }

    public final String d(String str, String str2) {
        return this.f19123a.getString(str, str2);
    }

    public final void f(String str, j jVar) {
        this.f19123a.edit().putString(str, jVar.i().toString()).apply();
    }

    public final boolean g(String str, boolean z8) {
        return this.f19123a.getBoolean(str, z8);
    }

    public final void h(String str) {
        this.f19123a.edit().remove(str).apply();
    }

    public final void i(String str, int i8) {
        this.f19123a.edit().putInt(str, i8).apply();
    }

    public final synchronized void j(String str, long j8) {
        this.f19123a.edit().putLong(str, j8).apply();
    }

    public final void k(String str, String str2) {
        this.f19123a.edit().putString(str, str2).apply();
    }

    public final void l(String str, boolean z8) {
        this.f19123a.edit().putBoolean(str, z8).apply();
    }
}
