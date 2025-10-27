package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class zzeg {

    /* renamed from: a, reason: collision with root package name */
    private final zzcz f8951a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8952b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8953c;

    /* renamed from: f, reason: collision with root package name */
    private final Class<?>[] f8956f;

    /* renamed from: d, reason: collision with root package name */
    private final int f8954d = 2;

    /* renamed from: e, reason: collision with root package name */
    private volatile Method f8955e = null;

    /* renamed from: g, reason: collision with root package name */
    private CountDownLatch f8957g = new CountDownLatch(1);

    public zzeg(zzcz zzczVar, String str, String str2, Class<?>... clsArr) {
        this.f8951a = zzczVar;
        this.f8952b = str;
        this.f8953c = str2;
        this.f8956f = clsArr;
        zzczVar.l().submit(new se(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        try {
            try {
                Class clsLoadClass = this.f8951a.m().loadClass(d(this.f8951a.o(), this.f8952b));
                if (clsLoadClass != null) {
                    this.f8955e = clsLoadClass.getMethod(d(this.f8951a.o(), this.f8953c), this.f8956f);
                    Method method = this.f8955e;
                }
            } catch (zzcl | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused) {
            }
        } finally {
            this.f8957g.countDown();
        }
    }

    private final String d(byte[] bArr, String str) throws zzcl, UnsupportedEncodingException {
        return new String(this.f8951a.n().b(bArr, str), "UTF-8");
    }

    public final Method c() {
        if (this.f8955e != null) {
            return this.f8955e;
        }
        try {
            if (this.f8957g.await(2L, TimeUnit.SECONDS)) {
                return this.f8955e;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
