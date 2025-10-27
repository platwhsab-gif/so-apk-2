package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

@zzadh
/* loaded from: classes.dex */
public final class zzajv implements zzgj {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8016a;

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private final zzajr f8017b;

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private final HashSet<zzajj> f8018c;

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    private final HashSet<zzaju> f8019d;

    public zzajv() {
        this(zzkb.d());
    }

    private zzajv(String str) {
        this.f8016a = new Object();
        this.f8018c = new HashSet<>();
        this.f8019d = new HashSet<>();
        this.f8017b = new zzajr(str);
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void a(boolean z8) {
        long jB = zzbv.m().b();
        if (!z8) {
            zzbv.j().z().R(jB);
            zzbv.j().z().r(this.f8017b.f8004d);
            return;
        }
        if (jB - zzbv.j().z().m0() > ((Long) zzkb.g().c(zznk.f9492i1)).longValue()) {
            this.f8017b.f8004d = -1;
        } else {
            this.f8017b.f8004d = zzbv.j().z().n0();
        }
    }

    public final Bundle b(Context context, zzajs zzajsVar, String str) {
        Bundle bundle;
        synchronized (this.f8016a) {
            bundle = new Bundle();
            bundle.putBundle("app", this.f8017b.c(context, str));
            Bundle bundle2 = new Bundle();
            Iterator<zzaju> it = this.f8019d.iterator();
            while (it.hasNext()) {
                zzaju next = it.next();
                bundle2.putBundle(next.c(), next.a());
            }
            bundle.putBundle("slots", bundle2);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator<zzajj> it2 = this.f8018c.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().a());
            }
            bundle.putParcelableArrayList("ads", arrayList);
            zzajsVar.l2(this.f8018c);
            this.f8018c.clear();
        }
        return bundle;
    }

    public final void c(zzajj zzajjVar) {
        synchronized (this.f8016a) {
            this.f8018c.add(zzajjVar);
        }
    }

    public final void d(zzaju zzajuVar) {
        synchronized (this.f8016a) {
            this.f8019d.add(zzajuVar);
        }
    }

    public final void e(zzjj zzjjVar, long j8) {
        synchronized (this.f8016a) {
            this.f8017b.b(zzjjVar, j8);
        }
    }

    public final void f(HashSet<zzajj> hashSet) {
        synchronized (this.f8016a) {
            this.f8018c.addAll(hashSet);
        }
    }

    public final void g() {
        synchronized (this.f8016a) {
            this.f8017b.d();
        }
    }

    public final void h() {
        synchronized (this.f8016a) {
            this.f8017b.e();
        }
    }
}
