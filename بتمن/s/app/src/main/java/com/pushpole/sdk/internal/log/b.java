package com.pushpole.sdk.internal.log;

import java.util.MissingFormatArgumentException;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    c f10866a;

    /* renamed from: b, reason: collision with root package name */
    e f10867b;

    /* renamed from: c, reason: collision with root package name */
    public String f10868c;

    /* renamed from: d, reason: collision with root package name */
    public String f10869d;

    /* renamed from: e, reason: collision with root package name */
    Object[] f10870e;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f10871f;

    /* renamed from: g, reason: collision with root package name */
    public long f10872g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10873h;

    public final e a() {
        if (this.f10867b == null) {
            this.f10867b = e.INFO;
        }
        return this.f10867b;
    }

    public final c b() {
        if (this.f10866a == null) {
            this.f10866a = new c();
        }
        return this.f10866a;
    }

    public final String c() {
        if (this.f10869d == null) {
            this.f10869d = "";
        }
        return this.f10869d;
    }

    public final Object[] d() {
        if (this.f10870e == null) {
            this.f10870e = new Object[0];
        }
        return this.f10870e;
    }

    public final String e() {
        try {
            return String.format(c(), d());
        } catch (MissingFormatArgumentException unused) {
            return c();
        }
    }
}
