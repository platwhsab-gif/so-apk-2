package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.NetworkExtras;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class zzlx {

    /* renamed from: g, reason: collision with root package name */
    private Date f9376g;

    /* renamed from: h, reason: collision with root package name */
    private String f9377h;

    /* renamed from: j, reason: collision with root package name */
    private Location f9379j;

    /* renamed from: l, reason: collision with root package name */
    private String f9381l;

    /* renamed from: m, reason: collision with root package name */
    private String f9382m;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9384o;

    /* renamed from: a, reason: collision with root package name */
    private final HashSet<String> f9370a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f9371b = new Bundle();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<Class<? extends NetworkExtras>, NetworkExtras> f9372c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<String> f9373d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final Bundle f9374e = new Bundle();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f9375f = new HashSet<>();

    /* renamed from: i, reason: collision with root package name */
    private int f9378i = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f9380k = false;

    /* renamed from: n, reason: collision with root package name */
    private int f9383n = -1;

    public final void b(Class<? extends MediationAdapter> cls, Bundle bundle) {
        this.f9371b.putBundle(cls.getName(), bundle);
    }

    public final void c(Date date) {
        this.f9376g = date;
    }

    public final void d(String str) {
        this.f9370a.add(str);
    }

    public final void e(String str) {
        this.f9373d.add(str);
    }

    public final void f(String str) {
        this.f9373d.remove(str);
    }

    public final void h(Location location) {
        this.f9379j = location;
    }

    public final void q(boolean z8) {
        this.f9383n = z8 ? 1 : 0;
    }

    public final void s(boolean z8) {
        this.f9384o = z8;
    }

    public final void x(int i8) {
        this.f9378i = i8;
    }
}
