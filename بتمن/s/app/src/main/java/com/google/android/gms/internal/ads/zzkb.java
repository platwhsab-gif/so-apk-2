package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
public final class zzkb {

    /* renamed from: g, reason: collision with root package name */
    private static final Object f9338g;

    /* renamed from: h, reason: collision with root package name */
    private static zzkb f9339h;

    /* renamed from: a, reason: collision with root package name */
    private final zzamu f9340a = new zzamu();

    /* renamed from: b, reason: collision with root package name */
    private final zzjr f9341b = new zzjr(new zzjh(), new zzjg(), new zzme(), new zzrv(), new zzahi(), new zzaao(), new zzrw());

    /* renamed from: c, reason: collision with root package name */
    private final String f9342c = zzamu.z();

    /* renamed from: d, reason: collision with root package name */
    private final zzng f9343d = new zzng();

    /* renamed from: e, reason: collision with root package name */
    private final zznh f9344e = new zznh();

    /* renamed from: f, reason: collision with root package name */
    private final zzni f9345f = new zzni();

    static {
        Object obj = new Object();
        f9338g = obj;
        zzkb zzkbVar = new zzkb();
        synchronized (obj) {
            f9339h = zzkbVar;
        }
    }

    protected zzkb() {
    }

    private static zzkb a() {
        zzkb zzkbVar;
        synchronized (f9338g) {
            zzkbVar = f9339h;
        }
        return zzkbVar;
    }

    public static zzamu b() {
        return a().f9340a;
    }

    public static zzjr c() {
        return a().f9341b;
    }

    public static String d() {
        return a().f9342c;
    }

    public static zznh e() {
        return a().f9344e;
    }

    public static zzng f() {
        return a().f9343d;
    }

    public static zzni g() {
        return a().f9345f;
    }
}
