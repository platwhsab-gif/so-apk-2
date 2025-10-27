package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

@zzadh
/* loaded from: classes.dex */
public final class zzgg {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9069a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private sf f9070b = null;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9071c = false;

    public final Activity a() {
        synchronized (this.f9069a) {
            if (!PlatformVersion.b()) {
                return null;
            }
            sf sfVar = this.f9070b;
            if (sfVar == null) {
                return null;
            }
            return sfVar.a();
        }
    }

    public final Context b() {
        synchronized (this.f9069a) {
            if (!PlatformVersion.b()) {
                return null;
            }
            sf sfVar = this.f9070b;
            if (sfVar == null) {
                return null;
            }
            return sfVar.b();
        }
    }

    public final void c(Context context) {
        synchronized (this.f9069a) {
            if (!this.f9071c) {
                if (!PlatformVersion.b()) {
                    return;
                }
                if (!((Boolean) zzkb.g().c(zznk.f9480g1)).booleanValue()) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    zzane.i("Can not cast Context to Application");
                    return;
                }
                if (this.f9070b == null) {
                    this.f9070b = new sf();
                }
                this.f9070b.e(application, context);
                this.f9071c = true;
            }
        }
    }

    public final void d(zzgj zzgjVar) {
        synchronized (this.f9069a) {
            if (PlatformVersion.b()) {
                if (((Boolean) zzkb.g().c(zznk.f9480g1)).booleanValue()) {
                    if (this.f9070b == null) {
                        this.f9070b = new sf();
                    }
                    this.f9070b.f(zzgjVar);
                }
            }
        }
    }
}
