package com.google.android.gms.common.internal;

import android.util.Log;

/* loaded from: classes.dex */
public abstract class zzc<TListener> {

    /* renamed from: a, reason: collision with root package name */
    private TListener f6114a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6115b = false;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6116c;

    public zzc(BaseGmsClient baseGmsClient, TListener tlistener) {
        this.f6116c = baseGmsClient;
        this.f6114a = tlistener;
    }

    protected abstract void a(TListener tlistener);

    protected abstract void b();

    public final void c() {
        TListener tlistener;
        synchronized (this) {
            tlistener = this.f6114a;
            if (this.f6115b) {
                String string = toString();
                StringBuilder sb = new StringBuilder(string.length() + 47);
                sb.append("Callback proxy ");
                sb.append(string);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (tlistener != null) {
            try {
                a(tlistener);
            } catch (RuntimeException e8) {
                throw e8;
            }
        }
        synchronized (this) {
            this.f6115b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f6114a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f6116c.f5957r) {
            this.f6116c.f5957r.remove(this);
        }
    }
}
