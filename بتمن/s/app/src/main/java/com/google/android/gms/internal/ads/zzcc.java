package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.ConditionVariable;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes.dex */
public class zzcc {

    /* renamed from: c, reason: collision with root package name */
    private static final ConditionVariable f8829c = new ConditionVariable();

    /* renamed from: d, reason: collision with root package name */
    protected static volatile zzhx f8830d = null;

    /* renamed from: e, reason: collision with root package name */
    private static volatile Random f8831e = null;

    /* renamed from: a, reason: collision with root package name */
    private zzcz f8832a;

    /* renamed from: b, reason: collision with root package name */
    protected volatile Boolean f8833b;

    public zzcc(zzcz zzczVar) {
        this.f8832a = zzczVar;
        zzczVar.l().execute(new be(this));
    }

    public static int c() {
        try {
            return Build.VERSION.SDK_INT >= 21 ? ThreadLocalRandom.current().nextInt() : d().nextInt();
        } catch (RuntimeException unused) {
            return d().nextInt();
        }
    }

    private static Random d() {
        if (f8831e == null) {
            synchronized (zzcc.class) {
                if (f8831e == null) {
                    f8831e = new Random();
                }
            }
        }
        return f8831e;
    }

    public final void b(int i8, int i9, long j8) throws IOException {
        try {
            f8829c.block();
            if (!this.f8833b.booleanValue() || f8830d == null) {
                return;
            }
            zzaw zzawVar = new zzaw();
            zzawVar.f8409c = this.f8832a.f8872a.getPackageName();
            zzawVar.f8410d = Long.valueOf(j8);
            zzhz zzhzVarA = f8830d.a(zzbfi.g(zzawVar));
            zzhzVarA.b(i9);
            zzhzVarA.c(i8);
            zzhzVarA.a();
        } catch (Exception unused) {
        }
    }
}
