package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzbaq {

    /* renamed from: a, reason: collision with root package name */
    int f8524a;

    /* renamed from: b, reason: collision with root package name */
    int f8525b;

    /* renamed from: c, reason: collision with root package name */
    private int f8526c;

    /* renamed from: d, reason: collision with root package name */
    ha f8527d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8528e;

    private zzbaq() {
        this.f8525b = 100;
        this.f8526c = Integer.MAX_VALUE;
        this.f8528e = false;
    }

    public static int B(int i8) {
        return (-(i8 & 1)) ^ (i8 >>> 1);
    }

    public static long C(long j8) {
        return (-(j8 & 1)) ^ (j8 >>> 1);
    }

    static zzbaq d(byte[] bArr, int i8, int i9, boolean z8) {
        ga gaVar = new ga(bArr, i8, i9, z8);
        try {
            gaVar.y(i9);
            return gaVar;
        } catch (zzbbu e8) {
            throw new IllegalArgumentException(e8);
        }
    }

    public abstract void A(int i8) throws IOException;

    public abstract double a() throws IOException;

    public abstract float b() throws IOException;

    public abstract String c() throws IOException;

    public abstract int e() throws IOException;

    public abstract long f() throws IOException;

    public abstract long g() throws IOException;

    public abstract int h() throws IOException;

    public abstract long i() throws IOException;

    public abstract int j() throws IOException;

    public abstract boolean k() throws IOException;

    public abstract String l() throws IOException;

    public abstract zzbah m() throws IOException;

    public abstract int n() throws IOException;

    public abstract int o() throws IOException;

    public abstract int p() throws IOException;

    public abstract long q() throws IOException;

    public abstract int r() throws IOException;

    public abstract long s() throws IOException;

    abstract long t() throws IOException;

    public abstract boolean u() throws IOException;

    public abstract int v();

    public abstract void w(int i8) throws zzbbu;

    public abstract boolean x(int i8) throws IOException;

    public abstract int y(int i8) throws zzbbu;

    public abstract void z(int i8);
}
