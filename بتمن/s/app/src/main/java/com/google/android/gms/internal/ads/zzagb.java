package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zzagb {
    private String A;
    private boolean B;

    /* renamed from: a, reason: collision with root package name */
    private int f7792a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7793b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7794c;

    /* renamed from: d, reason: collision with root package name */
    private int f7795d;

    /* renamed from: e, reason: collision with root package name */
    private int f7796e;

    /* renamed from: f, reason: collision with root package name */
    private int f7797f;

    /* renamed from: g, reason: collision with root package name */
    private String f7798g;

    /* renamed from: h, reason: collision with root package name */
    private int f7799h;

    /* renamed from: i, reason: collision with root package name */
    private int f7800i;

    /* renamed from: j, reason: collision with root package name */
    private int f7801j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7802k;

    /* renamed from: l, reason: collision with root package name */
    private int f7803l;

    /* renamed from: m, reason: collision with root package name */
    private double f7804m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7805n;

    /* renamed from: o, reason: collision with root package name */
    private String f7806o;

    /* renamed from: p, reason: collision with root package name */
    private String f7807p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7808q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f7809r;

    /* renamed from: s, reason: collision with root package name */
    private String f7810s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7811t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7812u;

    /* renamed from: v, reason: collision with root package name */
    private String f7813v;

    /* renamed from: w, reason: collision with root package name */
    private String f7814w;

    /* renamed from: x, reason: collision with root package name */
    private float f7815x;

    /* renamed from: y, reason: collision with root package name */
    private int f7816y;

    /* renamed from: z, reason: collision with root package name */
    private int f7817z;

    public zzagb(Context context) {
        DisplayMetrics displayMetrics;
        PackageManager packageManager = context.getPackageManager();
        d(context);
        e(context);
        g(context);
        Locale locale = Locale.getDefault();
        this.f7808q = a(packageManager, "geo:0,0?q=donuts") != null;
        this.f7809r = a(packageManager, "http://www.google.com") != null;
        this.f7810s = locale.getCountry();
        zzkb.b();
        this.f7811t = zzamu.x();
        this.f7812u = DeviceProperties.b(context);
        this.f7813v = locale.getLanguage();
        this.f7814w = c(context, packageManager);
        this.A = b(context, packageManager);
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.f7815x = displayMetrics.density;
        this.f7816y = displayMetrics.widthPixels;
        this.f7817z = displayMetrics.heightPixels;
    }

    public zzagb(Context context, zzaga zzagaVar) {
        context.getPackageManager();
        d(context);
        e(context);
        g(context);
        this.f7806o = Build.FINGERPRINT;
        this.f7807p = Build.DEVICE;
        this.B = PlatformVersion.c() && zzoh.g(context);
        this.f7808q = zzagaVar.f7767b;
        this.f7809r = zzagaVar.f7768c;
        this.f7810s = zzagaVar.f7770e;
        this.f7811t = zzagaVar.f7771f;
        this.f7812u = zzagaVar.f7772g;
        this.f7813v = zzagaVar.f7775j;
        this.f7814w = zzagaVar.f7776k;
        this.A = zzagaVar.f7777l;
        this.f7815x = zzagaVar.f7784s;
        this.f7816y = zzagaVar.f7785t;
        this.f7817z = zzagaVar.f7786u;
    }

    private static ResolveInfo a(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th) {
            zzbv.j().g(th, "DeviceInfo.getResolveInfo");
            return null;
        }
    }

    private static String b(Context context, PackageManager packageManager) {
        try {
            PackageInfo packageInfoE = Wrappers.a(context).e("com.android.vending", 128);
            if (packageInfoE != null) {
                int i8 = packageInfoE.versionCode;
                String str = packageInfoE.packageName;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                sb.append(i8);
                sb.append(".");
                sb.append(str);
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static String c(Context context, PackageManager packageManager) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoA = a(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoA == null || (activityInfo = resolveInfoA.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfoE = Wrappers.a(context).e(activityInfo.packageName, 0);
            if (packageInfoE != null) {
                int i8 = packageInfoE.versionCode;
                String str = activityInfo.packageName;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                sb.append(i8);
                sb.append(".");
                sb.append(str);
                return sb.toString();
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    private final void d(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                this.f7792a = audioManager.getMode();
                this.f7793b = audioManager.isMusicActive();
                this.f7794c = audioManager.isSpeakerphoneOn();
                this.f7795d = audioManager.getStreamVolume(3);
                this.f7796e = audioManager.getRingerMode();
                this.f7797f = audioManager.getStreamVolume(2);
                return;
            } catch (Throwable th) {
                zzbv.j().g(th, "DeviceInfo.gatherAudioInfo");
            }
        }
        this.f7792a = -2;
        this.f7793b = false;
        this.f7794c = false;
        this.f7795d = 0;
        this.f7796e = 0;
        this.f7797f = 0;
    }

    @TargetApi(16)
    private final void e(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f7798g = telephonyManager.getNetworkOperator();
        this.f7800i = telephonyManager.getNetworkType();
        this.f7801j = telephonyManager.getPhoneType();
        this.f7799h = -2;
        this.f7802k = false;
        this.f7803l = -1;
        zzbv.f();
        if (zzakk.d0(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.f7799h = activeNetworkInfo.getType();
                this.f7803l = activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.f7799h = -1;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                this.f7802k = connectivityManager.isActiveNetworkMetered();
            }
        }
    }

    private final void g(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            this.f7804m = -1.0d;
            this.f7805n = false;
        } else {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.f7804m = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            this.f7805n = intExtra == 2 || intExtra == 5;
        }
    }

    public final zzaga f() {
        return new zzaga(this.f7792a, this.f7808q, this.f7809r, this.f7798g, this.f7810s, this.f7811t, this.f7812u, this.f7793b, this.f7794c, this.f7813v, this.f7814w, this.A, this.f7795d, this.f7799h, this.f7800i, this.f7801j, this.f7796e, this.f7797f, this.f7815x, this.f7816y, this.f7817z, this.f7804m, this.f7805n, this.f7802k, this.f7803l, this.f7806o, this.B, this.f7807p);
    }
}
