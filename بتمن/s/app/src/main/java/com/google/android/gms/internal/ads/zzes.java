package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

@zzadh
/* loaded from: classes.dex */
public final class zzes implements zzfa {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8975a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final WeakHashMap<zzajh, zzet> f8976b = new WeakHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<zzet> f8977c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    private final Context f8978d;

    /* renamed from: e, reason: collision with root package name */
    private final zzang f8979e;

    /* renamed from: f, reason: collision with root package name */
    private final zzvf f8980f;

    public zzes(Context context, zzang zzangVar) {
        this.f8978d = context.getApplicationContext();
        this.f8979e = zzangVar;
        this.f8980f = new zzvf(context.getApplicationContext(), zzangVar, (String) zzkb.g().c(zznk.f9448b));
    }

    private final boolean f(zzajh zzajhVar) {
        boolean z8;
        synchronized (this.f8975a) {
            zzet zzetVar = this.f8976b.get(zzajhVar);
            z8 = zzetVar != null && zzetVar.s();
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzfa
    public final void a(zzet zzetVar) {
        synchronized (this.f8975a) {
            if (!zzetVar.s()) {
                this.f8977c.remove(zzetVar);
                Iterator<Map.Entry<zzajh, zzet>> it = this.f8976b.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue() == zzetVar) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final void b(zzjn zzjnVar, zzajh zzajhVar) {
        c(zzjnVar, zzajhVar, zzajhVar.f7931b.getView());
    }

    public final void c(zzjn zzjnVar, zzajh zzajhVar, View view) {
        e(zzjnVar, zzajhVar, new zzez(view, zzajhVar), null);
    }

    public final void d(zzjn zzjnVar, zzajh zzajhVar, View view, zzaqw zzaqwVar) {
        e(zzjnVar, zzajhVar, new zzez(view, zzajhVar), zzaqwVar);
    }

    public final void e(zzjn zzjnVar, zzajh zzajhVar, zzgd zzgdVar, zzaqw zzaqwVar) {
        zzet zzetVar;
        synchronized (this.f8975a) {
            if (f(zzajhVar)) {
                zzetVar = this.f8976b.get(zzajhVar);
            } else {
                zzet zzetVar2 = new zzet(this.f8978d, zzjnVar, zzajhVar, this.f8979e, zzgdVar);
                zzetVar2.h(this);
                this.f8976b.put(zzajhVar, zzetVar2);
                this.f8977c.add(zzetVar2);
                zzetVar = zzetVar2;
            }
            zzetVar.i(zzaqwVar != null ? new zzfb(zzetVar, zzaqwVar) : new zzff(zzetVar, this.f8980f, this.f8978d));
        }
    }

    public final void g(zzajh zzajhVar) {
        synchronized (this.f8975a) {
            zzet zzetVar = this.f8976b.get(zzajhVar);
            if (zzetVar != null) {
                zzetVar.q();
            }
        }
    }

    public final void h(zzajh zzajhVar) {
        synchronized (this.f8975a) {
            zzet zzetVar = this.f8976b.get(zzajhVar);
            if (zzetVar != null) {
                zzetVar.d();
            }
        }
    }

    public final void i(zzajh zzajhVar) {
        synchronized (this.f8975a) {
            zzet zzetVar = this.f8976b.get(zzajhVar);
            if (zzetVar != null) {
                zzetVar.b();
            }
        }
    }

    public final void j(zzajh zzajhVar) {
        synchronized (this.f8975a) {
            zzet zzetVar = this.f8976b.get(zzajhVar);
            if (zzetVar != null) {
                zzetVar.c();
            }
        }
    }
}
