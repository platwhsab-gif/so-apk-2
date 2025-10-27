package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzhd {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f9119a = new ag(this);

    /* renamed from: b, reason: collision with root package name */
    private final Object f9120b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private zzhk f9121c;

    /* renamed from: d, reason: collision with root package name */
    private Context f9122d;

    /* renamed from: e, reason: collision with root package name */
    private zzho f9123e;

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        synchronized (this.f9120b) {
            if (this.f9122d != null && this.f9121c == null) {
                zzhk zzhkVar = new zzhk(this.f9122d, zzbv.u().b(), new cg(this), new dg(this));
                this.f9121c = zzhkVar;
                zzhkVar.v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        synchronized (this.f9120b) {
            zzhk zzhkVar = this.f9121c;
            if (zzhkVar == null) {
                return;
            }
            if (zzhkVar.a() || this.f9121c.g()) {
                this.f9121c.e();
            }
            this.f9121c = null;
            this.f9123e = null;
            Binder.flushPendingCommands();
        }
    }

    static /* synthetic */ zzhk e(zzhd zzhdVar, zzhk zzhkVar) {
        zzhdVar.f9121c = null;
        return null;
    }

    public final void c(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f9120b) {
            if (this.f9122d != null) {
                return;
            }
            this.f9122d = context.getApplicationContext();
            if (((Boolean) zzkb.g().c(zznk.O3)).booleanValue()) {
                a();
            } else {
                if (((Boolean) zzkb.g().c(zznk.N3)).booleanValue()) {
                    zzbv.i().d(new bg(this));
                }
            }
        }
    }

    public final zzhi d(zzhl zzhlVar) {
        synchronized (this.f9120b) {
            zzho zzhoVar = this.f9123e;
            if (zzhoVar == null) {
                return new zzhi();
            }
            try {
                return zzhoVar.G5(zzhlVar);
            } catch (RemoteException e8) {
                zzane.d("Unable to call into cache service.", e8);
                return new zzhi();
            }
        }
    }

    public final void k() {
        if (((Boolean) zzkb.g().c(zznk.P3)).booleanValue()) {
            synchronized (this.f9120b) {
                a();
                zzbv.f();
                Handler handler = zzakk.f8052h;
                handler.removeCallbacks(this.f9119a);
                zzbv.f();
                handler.postDelayed(this.f9119a, ((Long) zzkb.g().c(zznk.Q3)).longValue());
            }
        }
    }
}
