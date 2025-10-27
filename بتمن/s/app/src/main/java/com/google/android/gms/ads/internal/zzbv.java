package com.google.android.gms.ads.internal;

import android.os.Build;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.overlay.zzu;
import com.google.android.gms.ads.internal.overlay.zzv;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.ads.zzaan;
import com.google.android.gms.internal.ads.zzabl;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzadi;
import com.google.android.gms.internal.ads.zzagc;
import com.google.android.gms.internal.ads.zzaiy;
import com.google.android.gms.internal.ads.zzajm;
import com.google.android.gms.internal.ads.zzajv;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzakq;
import com.google.android.gms.internal.ads.zzakv;
import com.google.android.gms.internal.ads.zzakw;
import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzaky;
import com.google.android.gms.internal.ads.zzakz;
import com.google.android.gms.internal.ads.zzala;
import com.google.android.gms.internal.ads.zzalb;
import com.google.android.gms.internal.ads.zzalk;
import com.google.android.gms.internal.ads.zzamg;
import com.google.android.gms.internal.ads.zzamh;
import com.google.android.gms.internal.ads.zzamq;
import com.google.android.gms.internal.ads.zzaok;
import com.google.android.gms.internal.ads.zzaor;
import com.google.android.gms.internal.ads.zzaqg;
import com.google.android.gms.internal.ads.zzarc;
import com.google.android.gms.internal.ads.zzgg;
import com.google.android.gms.internal.ads.zzhc;
import com.google.android.gms.internal.ads.zzhd;
import com.google.android.gms.internal.ads.zzhr;
import com.google.android.gms.internal.ads.zznp;
import com.google.android.gms.internal.ads.zztw;
import com.google.android.gms.internal.ads.zzuq;
import com.google.android.gms.internal.ads.zzwg;
import com.google.android.gms.internal.ads.zzxg;

@zzadh
/* loaded from: classes.dex */
public final class zzbv {
    private static final Object I;
    private static zzbv J;
    private final zzhr A;
    private final zzaiy B;
    private final zzaqg C;
    private final zzaor D;
    private final zzuq E;
    private final zzalb F;
    private final zzamq G;
    private final zzajv H;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.overlay.zza f5285a = new com.google.android.gms.ads.internal.overlay.zza();

    /* renamed from: b, reason: collision with root package name */
    private final zzadi f5286b = new zzadi();

    /* renamed from: c, reason: collision with root package name */
    private final zzl f5287c = new zzl();

    /* renamed from: d, reason: collision with root package name */
    private final zzabl f5288d = new zzabl();

    /* renamed from: e, reason: collision with root package name */
    private final zzakk f5289e = new zzakk();

    /* renamed from: f, reason: collision with root package name */
    private final zzarc f5290f = new zzarc();

    /* renamed from: g, reason: collision with root package name */
    private final zzakq f5291g;

    /* renamed from: h, reason: collision with root package name */
    private final zzgg f5292h;

    /* renamed from: i, reason: collision with root package name */
    private final zzajm f5293i;

    /* renamed from: j, reason: collision with root package name */
    private final zzhc f5294j;

    /* renamed from: k, reason: collision with root package name */
    private final zzhd f5295k;

    /* renamed from: l, reason: collision with root package name */
    private final Clock f5296l;

    /* renamed from: m, reason: collision with root package name */
    private final zzad f5297m;

    /* renamed from: n, reason: collision with root package name */
    private final zznp f5298n;

    /* renamed from: o, reason: collision with root package name */
    private final zzalk f5299o;

    /* renamed from: p, reason: collision with root package name */
    private final zzagc f5300p;

    /* renamed from: q, reason: collision with root package name */
    private final zzaok f5301q;

    /* renamed from: r, reason: collision with root package name */
    private final zztw f5302r;

    /* renamed from: s, reason: collision with root package name */
    private final zzwg f5303s;

    /* renamed from: t, reason: collision with root package name */
    private final zzamg f5304t;

    /* renamed from: u, reason: collision with root package name */
    private final zzu f5305u;

    /* renamed from: v, reason: collision with root package name */
    private final zzv f5306v;

    /* renamed from: w, reason: collision with root package name */
    private final zzxg f5307w;

    /* renamed from: x, reason: collision with root package name */
    private final zzamh f5308x;

    /* renamed from: y, reason: collision with root package name */
    private final zzbb f5309y;

    /* renamed from: z, reason: collision with root package name */
    private final zzaan f5310z;

    static {
        Object obj = new Object();
        I = obj;
        zzbv zzbvVar = new zzbv();
        synchronized (obj) {
            J = zzbvVar;
        }
    }

    protected zzbv() {
        int i8 = Build.VERSION.SDK_INT;
        this.f5291g = i8 >= 21 ? new zzala() : i8 >= 19 ? new zzakz() : i8 >= 18 ? new zzakx() : i8 >= 17 ? new zzakw() : i8 >= 16 ? new zzaky() : new zzakv();
        this.f5292h = new zzgg();
        this.f5293i = new zzajm();
        this.H = new zzajv();
        this.f5294j = new zzhc();
        this.f5295k = new zzhd();
        this.f5296l = DefaultClock.d();
        this.f5297m = new zzad();
        this.f5298n = new zznp();
        this.f5299o = new zzalk();
        this.f5300p = new zzagc();
        this.E = new zzuq();
        this.f5301q = new zzaok();
        this.f5302r = new zztw();
        this.f5303s = new zzwg();
        this.f5304t = new zzamg();
        this.f5305u = new zzu();
        this.f5306v = new zzv();
        this.f5307w = new zzxg();
        this.f5308x = new zzamh();
        this.f5309y = new zzbb();
        this.f5310z = new zzaan();
        this.A = new zzhr();
        this.B = new zzaiy();
        this.C = new zzaqg();
        this.D = new zzaor();
        this.F = new zzalb();
        this.G = new zzamq();
    }

    public static zzaqg A() {
        return a().C;
    }

    public static zzaor B() {
        return a().D;
    }

    public static zzaiy C() {
        return a().B;
    }

    public static zzuq D() {
        return a().E;
    }

    public static zzalb E() {
        return a().F;
    }

    public static zzamq F() {
        return a().G;
    }

    private static zzbv a() {
        zzbv zzbvVar;
        synchronized (I) {
            zzbvVar = J;
        }
        return zzbvVar;
    }

    public static zzadi b() {
        return a().f5286b;
    }

    public static com.google.android.gms.ads.internal.overlay.zza c() {
        return a().f5285a;
    }

    public static zzl d() {
        return a().f5287c;
    }

    public static zzabl e() {
        return a().f5288d;
    }

    public static zzakk f() {
        return a().f5289e;
    }

    public static zzarc g() {
        return a().f5290f;
    }

    public static zzakq h() {
        return a().f5291g;
    }

    public static zzgg i() {
        return a().f5292h;
    }

    public static zzajm j() {
        return a().f5293i;
    }

    public static zzajv k() {
        return a().H;
    }

    public static zzhd l() {
        return a().f5295k;
    }

    public static Clock m() {
        return a().f5296l;
    }

    public static zzad n() {
        return a().f5297m;
    }

    public static zznp o() {
        return a().f5298n;
    }

    public static zzalk p() {
        return a().f5299o;
    }

    public static zzagc q() {
        return a().f5300p;
    }

    public static zzaok r() {
        return a().f5301q;
    }

    public static zztw s() {
        return a().f5302r;
    }

    public static zzwg t() {
        return a().f5303s;
    }

    public static zzamg u() {
        return a().f5304t;
    }

    public static zzaan v() {
        return a().f5310z;
    }

    public static zzu w() {
        return a().f5305u;
    }

    public static zzv x() {
        return a().f5306v;
    }

    public static zzxg y() {
        return a().f5307w;
    }

    public static zzamh z() {
        return a().f5308x;
    }
}
