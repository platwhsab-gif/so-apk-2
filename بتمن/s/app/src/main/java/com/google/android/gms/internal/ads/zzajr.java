package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzajr {

    /* renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    private final String f8007g;

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private long f8001a = -1;

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private long f8002b = -1;

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private int f8003c = -1;

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    int f8004d = -1;

    /* renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private long f8005e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final Object f8006f = new Object();

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    private int f8008h = 0;

    /* renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    private int f8009i = 0;

    public zzajr(String str) {
        this.f8007g = str;
    }

    private static boolean a(Context context) {
        int identifier = context.getResources().getIdentifier("Theme.Translucent", "style", "android");
        if (identifier == 0) {
            zzane.h("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            return false;
        }
        try {
            if (identifier == context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                return true;
            }
            zzane.h("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            zzane.i("Fail to fetch AdActivity theme");
            zzane.h("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            return false;
        }
    }

    public final void b(zzjj zzjjVar, long j8) {
        Bundle bundle;
        synchronized (this.f8006f) {
            long jM0 = zzbv.j().z().m0();
            long jB = zzbv.m().b();
            if (this.f8002b == -1) {
                if (jB - jM0 > ((Long) zzkb.g().c(zznk.f9492i1)).longValue()) {
                    this.f8004d = -1;
                } else {
                    this.f8004d = zzbv.j().z().n0();
                }
                this.f8002b = j8;
            }
            this.f8001a = j8;
            if (zzjjVar == null || (bundle = zzjjVar.f9281i) == null || bundle.getInt("gw", 2) != 1) {
                this.f8003c++;
                int i8 = this.f8004d + 1;
                this.f8004d = i8;
                if (i8 == 0) {
                    this.f8005e = 0L;
                    zzbv.j().z().T(jB);
                } else {
                    this.f8005e = jB - zzbv.j().z().o0();
                }
            }
        }
    }

    public final Bundle c(Context context, String str) {
        Bundle bundle;
        synchronized (this.f8006f) {
            bundle = new Bundle();
            bundle.putString("session_id", this.f8007g);
            bundle.putLong("basets", this.f8002b);
            bundle.putLong("currts", this.f8001a);
            bundle.putString("seq_num", str);
            bundle.putInt("preqs", this.f8003c);
            bundle.putInt("preqs_in_session", this.f8004d);
            bundle.putLong("time_in_session", this.f8005e);
            bundle.putInt("pclick", this.f8008h);
            bundle.putInt("pimp", this.f8009i);
            bundle.putBoolean("support_transparent_background", a(context));
        }
        return bundle;
    }

    public final void d() {
        synchronized (this.f8006f) {
            this.f8009i++;
        }
    }

    public final void e() {
        synchronized (this.f8006f) {
            this.f8008h++;
        }
    }
}
