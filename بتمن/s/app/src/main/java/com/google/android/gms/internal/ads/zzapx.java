package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.TimeUnit;

@zzadh
/* loaded from: classes.dex */
public final class zzapx {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8242a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8243b;

    /* renamed from: c, reason: collision with root package name */
    private final zzang f8244c;

    /* renamed from: d, reason: collision with root package name */
    private final zznv f8245d;

    /* renamed from: e, reason: collision with root package name */
    private final zznx f8246e;

    /* renamed from: g, reason: collision with root package name */
    private final long[] f8248g;

    /* renamed from: h, reason: collision with root package name */
    private final String[] f8249h;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8254m;

    /* renamed from: n, reason: collision with root package name */
    private zzapg f8255n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f8256o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f8257p;

    /* renamed from: f, reason: collision with root package name */
    private final zzalp f8247f = new zzals().a("min_1", Double.MIN_VALUE, 1.0d).a("1_5", 1.0d, 5.0d).a("5_10", 5.0d, 10.0d).a("10_20", 10.0d, 20.0d).a("20_30", 20.0d, 30.0d).a("30_max", 30.0d, Double.MAX_VALUE).e();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8250i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8251j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8252k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f8253l = false;

    /* renamed from: q, reason: collision with root package name */
    private long f8258q = -1;

    public zzapx(Context context, zzang zzangVar, String str, zznx zznxVar, zznv zznvVar) {
        this.f8242a = context;
        this.f8244c = zzangVar;
        this.f8243b = str;
        this.f8246e = zznxVar;
        this.f8245d = zznvVar;
        String str2 = (String) zzkb.g().c(zznk.E);
        if (str2 == null) {
            this.f8249h = new String[0];
            this.f8248g = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, ",");
        this.f8249h = new String[strArrSplit.length];
        this.f8248g = new long[strArrSplit.length];
        for (int i8 = 0; i8 < strArrSplit.length; i8++) {
            try {
                this.f8248g[i8] = Long.parseLong(strArrSplit[i8]);
            } catch (NumberFormatException e8) {
                zzane.e("Unable to parse frame hash target time number.", e8);
                this.f8248g[i8] = -1;
            }
        }
    }

    public final void a() {
        if (!((Boolean) zzkb.g().c(zznk.D)).booleanValue() || this.f8256o) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "native-player-metrics");
        bundle.putString("request", this.f8243b);
        bundle.putString("player", this.f8255n.h());
        for (zzalr zzalrVar : this.f8247f.c()) {
            String strValueOf = String.valueOf(zzalrVar.f8090a);
            bundle.putString(strValueOf.length() != 0 ? "fps_c_".concat(strValueOf) : new String("fps_c_"), Integer.toString(zzalrVar.f8094e));
            String strValueOf2 = String.valueOf(zzalrVar.f8090a);
            bundle.putString(strValueOf2.length() != 0 ? "fps_p_".concat(strValueOf2) : new String("fps_p_"), Double.toString(zzalrVar.f8093d));
        }
        int i8 = 0;
        while (true) {
            long[] jArr = this.f8248g;
            if (i8 >= jArr.length) {
                zzbv.f().m(this.f8242a, this.f8244c.f8152g, "gmob-apps", bundle, true);
                this.f8256o = true;
                return;
            }
            String str = this.f8249h[i8];
            if (str != null) {
                String strValueOf3 = String.valueOf(Long.valueOf(jArr[i8]));
                StringBuilder sb = new StringBuilder(strValueOf3.length() + 3);
                sb.append("fh_");
                sb.append(strValueOf3);
                bundle.putString(sb.toString(), str);
            }
            i8++;
        }
    }

    public final void b(zzapg zzapgVar) {
        zznq.a(this.f8246e, this.f8245d, "vpc2");
        this.f8250i = true;
        zznx zznxVar = this.f8246e;
        if (zznxVar != null) {
            zznxVar.f("vpn", zzapgVar.h());
        }
        this.f8255n = zzapgVar;
    }

    public final void c(zzapg zzapgVar) {
        if (this.f8252k && !this.f8253l) {
            if (zzakb.m() && !this.f8253l) {
                zzakb.l("VideoMetricsMixin first frame");
            }
            zznq.a(this.f8246e, this.f8245d, "vff2");
            this.f8253l = true;
        }
        long jC = zzbv.m().c();
        if (this.f8254m && this.f8257p && this.f8258q != -1) {
            double nanos = TimeUnit.SECONDS.toNanos(1L);
            double d8 = jC - this.f8258q;
            Double.isNaN(nanos);
            Double.isNaN(d8);
            this.f8247f.a(nanos / d8);
        }
        this.f8257p = this.f8254m;
        this.f8258q = jC;
        long jLongValue = ((Long) zzkb.g().c(zznk.F)).longValue();
        long currentPosition = zzapgVar.getCurrentPosition();
        int i8 = 0;
        while (true) {
            String[] strArr = this.f8249h;
            if (i8 >= strArr.length) {
                return;
            }
            if (strArr[i8] == null && jLongValue > Math.abs(currentPosition - this.f8248g[i8])) {
                String[] strArr2 = this.f8249h;
                int i9 = 8;
                Bitmap bitmap = zzapgVar.getBitmap(8, 8);
                long j8 = 63;
                int i10 = 0;
                long j9 = 0;
                while (i10 < i9) {
                    int i11 = 0;
                    while (i11 < i9) {
                        int pixel = bitmap.getPixel(i11, i10);
                        j9 |= ((Color.blue(pixel) + Color.red(pixel)) + Color.green(pixel) > 128 ? 1L : 0L) << ((int) j8);
                        i11++;
                        j8--;
                        i9 = 8;
                    }
                    i10++;
                    i9 = 8;
                }
                strArr2[i8] = String.format("%016X", Long.valueOf(j9));
                return;
            }
            i8++;
        }
    }

    public final void d() {
        if (!this.f8250i || this.f8251j) {
            return;
        }
        zznq.a(this.f8246e, this.f8245d, "vfr2");
        this.f8251j = true;
    }

    public final void e() {
        this.f8254m = true;
        if (!this.f8251j || this.f8252k) {
            return;
        }
        zznq.a(this.f8246e, this.f8245d, "vfp2");
        this.f8252k = true;
    }

    public final void f() {
        this.f8254m = false;
    }
}
