package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.ConditionVariable;
import com.google.android.gms.common.GooglePlayServicesUtilLight;

@zzadh
/* loaded from: classes.dex */
public final class zzni {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9437a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final ConditionVariable f9438b = new ConditionVariable();

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f9439c = false;

    /* renamed from: d, reason: collision with root package name */
    private SharedPreferences f9440d = null;

    /* renamed from: e, reason: collision with root package name */
    private Context f9441e;

    public final void a(Context context) {
        if (this.f9439c) {
            return;
        }
        synchronized (this.f9437a) {
            if (this.f9439c) {
                return;
            }
            this.f9441e = context.getApplicationContext() == null ? context : context.getApplicationContext();
            try {
                Context contextD = GooglePlayServicesUtilLight.d(context);
                if (contextD == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    contextD = context;
                }
                if (contextD == null) {
                    return;
                }
                zzkb.e();
                this.f9440d = contextD.getSharedPreferences("google_ads_flags", 0);
                this.f9439c = true;
            } finally {
                this.f9438b.open();
            }
        }
    }

    public final <T> T c(zzna<T> zznaVar) {
        if (!this.f9438b.block(5000L)) {
            throw new IllegalStateException("Flags.initialize() was not called!");
        }
        if (!this.f9439c || this.f9440d == null) {
            synchronized (this.f9437a) {
                if (this.f9439c && this.f9440d != null) {
                }
                return zznaVar.m();
            }
        }
        return (T) zzaml.a(this.f9441e, new ah(this, zznaVar));
    }
}
