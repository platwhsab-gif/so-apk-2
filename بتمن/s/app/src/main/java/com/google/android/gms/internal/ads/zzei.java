package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public abstract class zzei implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private final String f8958a = getClass().getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    protected final zzcz f8959b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8960c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8961d;

    /* renamed from: e, reason: collision with root package name */
    protected final zzba f8962e;

    /* renamed from: f, reason: collision with root package name */
    protected Method f8963f;

    /* renamed from: g, reason: collision with root package name */
    private final int f8964g;

    /* renamed from: h, reason: collision with root package name */
    private final int f8965h;

    public zzei(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        this.f8959b = zzczVar;
        this.f8960c = str;
        this.f8961d = str2;
        this.f8962e = zzbaVar;
        this.f8964g = i8;
        this.f8965h = i9;
    }

    protected abstract void a() throws IllegalAccessException, InvocationTargetException;

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        long jNanoTime;
        Method methodE;
        int i8;
        try {
            jNanoTime = System.nanoTime();
            methodE = this.f8959b.e(this.f8960c, this.f8961d);
            this.f8963f = methodE;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        if (methodE == null) {
            return null;
        }
        a();
        zzcc zzccVarQ = this.f8959b.q();
        if (zzccVarQ != null && (i8 = this.f8964g) != Integer.MIN_VALUE) {
            zzccVarQ.b(this.f8965h, i8, (System.nanoTime() - jNanoTime) / 1000);
        }
        return null;
    }
}
