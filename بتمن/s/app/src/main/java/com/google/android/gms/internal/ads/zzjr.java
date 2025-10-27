package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

@zzadh
/* loaded from: classes.dex */
public class zzjr {

    /* renamed from: a, reason: collision with root package name */
    private zzld f9328a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f9329b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final zzjh f9330c;

    /* renamed from: d, reason: collision with root package name */
    private final zzjg f9331d;

    /* renamed from: e, reason: collision with root package name */
    private final zzme f9332e;

    /* renamed from: f, reason: collision with root package name */
    private final zzrv f9333f;

    /* renamed from: g, reason: collision with root package name */
    private final zzahi f9334g;

    /* renamed from: h, reason: collision with root package name */
    private final zzaao f9335h;

    /* renamed from: i, reason: collision with root package name */
    private final zzrw f9336i;

    abstract class a<T> {
        a() {
        }

        protected abstract T a(zzld zzldVar) throws RemoteException;

        protected abstract T b() throws RemoteException;

        protected final T c() {
            zzld zzldVarK = zzjr.this.k();
            if (zzldVarK == null) {
                zzane.i("ClientApi class cannot be loaded.");
                return null;
            }
            try {
                return a(zzldVarK);
            } catch (RemoteException e8) {
                zzane.e("Cannot invoke local loader using ClientApi class", e8);
                return null;
            }
        }

        protected final T d() {
            try {
                return b();
            } catch (RemoteException e8) {
                zzane.e("Cannot invoke remote loader", e8);
                return null;
            }
        }
    }

    public zzjr(zzjh zzjhVar, zzjg zzjgVar, zzme zzmeVar, zzrv zzrvVar, zzahi zzahiVar, zzaao zzaaoVar, zzrw zzrwVar) {
        this.f9330c = zzjhVar;
        this.f9331d = zzjgVar;
        this.f9332e = zzmeVar;
        this.f9333f = zzrvVar;
        this.f9334g = zzahiVar;
        this.f9335h = zzaaoVar;
        this.f9336i = zzrwVar;
    }

    static <T> T b(Context context, boolean z8, a<T> aVar) {
        if (!z8) {
            zzkb.b();
            if (!zzamu.n(context)) {
                zzane.f("Google Play Services is not available");
                z8 = true;
            }
        }
        zzkb.b();
        int iP = zzamu.p(context);
        zzkb.b();
        boolean z9 = iP <= zzamu.o(context) ? z8 : true;
        zznk.a(context);
        if (((Boolean) zzkb.g().c(zznk.f9549r4)).booleanValue()) {
            z9 = false;
        }
        if (z9) {
            T tC = aVar.c();
            return tC == null ? aVar.d() : tC;
        }
        T tD = aVar.d();
        return tD == null ? aVar.c() : tD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        zzkb.b().d(context, null, "gmob-apps", bundle, true);
    }

    private static zzld j() {
        try {
            Object objNewInstance = zzjr.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").newInstance();
            if (objNewInstance instanceof IBinder) {
                return zzle.asInterface((IBinder) objNewInstance);
            }
            zzane.i("ClientApi class is not an instance of IBinder");
            return null;
        } catch (Exception e8) {
            zzane.e("Failed to instantiate ClientApi class.", e8);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzld k() {
        zzld zzldVar;
        synchronized (this.f9329b) {
            if (this.f9328a == null) {
                this.f9328a = j();
            }
            zzldVar = this.f9328a;
        }
        return zzldVar;
    }

    public final zzaap e(Activity activity) {
        Intent intent = activity.getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            zzane.a("useClientJar flag not found in activity intent extras.");
        }
        return (zzaap) b(activity, booleanExtra, new ng(this, activity));
    }

    public final zzkn g(Context context, String str, zzxn zzxnVar) {
        return (zzkn) b(context, false, new lg(this, context, str, zzxnVar));
    }
}
