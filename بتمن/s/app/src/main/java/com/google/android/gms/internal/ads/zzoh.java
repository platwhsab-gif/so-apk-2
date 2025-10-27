package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzoh implements zzbfy {

    /* renamed from: a, reason: collision with root package name */
    private l.f f9630a;

    /* renamed from: b, reason: collision with root package name */
    private l.c f9631b;

    /* renamed from: c, reason: collision with root package name */
    private l.e f9632c;

    /* renamed from: d, reason: collision with root package name */
    private zzoi f9633d;

    public static boolean g(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
            for (int i8 = 0; i8 < listQueryIntentActivities.size(); i8++) {
                if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i8).activityInfo.name)) {
                    return resolveInfoResolveActivity.activityInfo.packageName.equals(zzbfw.a(context));
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbfy
    public final void a(l.c cVar) {
        this.f9631b = cVar;
        cVar.g(0L);
        zzoi zzoiVar = this.f9633d;
        if (zzoiVar != null) {
            zzoiVar.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfy
    public final void b() {
        this.f9631b = null;
        this.f9630a = null;
        zzoi zzoiVar = this.f9633d;
        if (zzoiVar != null) {
            zzoiVar.b();
        }
    }

    public final boolean c(Uri uri, Bundle bundle, List<Bundle> list) {
        l.c cVar = this.f9631b;
        if (cVar == null) {
            return false;
        }
        if (cVar == null) {
            this.f9630a = null;
        } else if (this.f9630a == null) {
            this.f9630a = cVar.e(null);
        }
        l.f fVar = this.f9630a;
        if (fVar == null) {
            return false;
        }
        return fVar.c(uri, null, null);
    }

    public final void d(zzoi zzoiVar) {
        this.f9633d = zzoiVar;
    }

    public final void e(Activity activity) {
        l.e eVar = this.f9632c;
        if (eVar == null) {
            return;
        }
        activity.unbindService(eVar);
        this.f9631b = null;
        this.f9630a = null;
        this.f9632c = null;
    }

    public final void f(Activity activity) {
        String strA;
        if (this.f9631b == null && (strA = zzbfw.a(activity)) != null) {
            zzbfx zzbfxVar = new zzbfx(this);
            this.f9632c = zzbfxVar;
            l.c.a(activity, strA, zzbfxVar);
        }
    }
}
