package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public final class zzlw {

    /* renamed from: a, reason: collision with root package name */
    private final Date f9354a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9355b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9356c;

    /* renamed from: d, reason: collision with root package name */
    private final Set<String> f9357d;

    /* renamed from: e, reason: collision with root package name */
    private final Location f9358e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f9359f;

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f9360g;

    /* renamed from: h, reason: collision with root package name */
    private final Map<Class<? extends NetworkExtras>, NetworkExtras> f9361h;

    /* renamed from: i, reason: collision with root package name */
    private final String f9362i;

    /* renamed from: j, reason: collision with root package name */
    private final String f9363j;

    /* renamed from: k, reason: collision with root package name */
    private final SearchAdRequest f9364k;

    /* renamed from: l, reason: collision with root package name */
    private final int f9365l;

    /* renamed from: m, reason: collision with root package name */
    private final Set<String> f9366m;

    /* renamed from: n, reason: collision with root package name */
    private final Bundle f9367n;

    /* renamed from: o, reason: collision with root package name */
    private final Set<String> f9368o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f9369p;

    public zzlw(zzlx zzlxVar) {
        this(zzlxVar, null);
    }

    public zzlw(zzlx zzlxVar, SearchAdRequest searchAdRequest) {
        this.f9354a = zzlxVar.f9376g;
        this.f9355b = zzlxVar.f9377h;
        this.f9356c = zzlxVar.f9378i;
        this.f9357d = Collections.unmodifiableSet(zzlxVar.f9370a);
        this.f9358e = zzlxVar.f9379j;
        this.f9359f = zzlxVar.f9380k;
        this.f9360g = zzlxVar.f9371b;
        this.f9361h = Collections.unmodifiableMap(zzlxVar.f9372c);
        this.f9362i = zzlxVar.f9381l;
        this.f9363j = zzlxVar.f9382m;
        this.f9364k = searchAdRequest;
        this.f9365l = zzlxVar.f9383n;
        this.f9366m = Collections.unmodifiableSet(zzlxVar.f9373d);
        this.f9367n = zzlxVar.f9374e;
        this.f9368o = Collections.unmodifiableSet(zzlxVar.f9375f);
        this.f9369p = zzlxVar.f9384o;
    }

    public final Date a() {
        return this.f9354a;
    }

    public final String b() {
        return this.f9355b;
    }

    public final Bundle c() {
        return this.f9367n;
    }

    public final int d() {
        return this.f9356c;
    }

    public final Set<String> e() {
        return this.f9357d;
    }

    public final Location f() {
        return this.f9358e;
    }

    public final boolean g() {
        return this.f9359f;
    }

    public final Bundle h(Class<? extends MediationAdapter> cls) {
        return this.f9360g.getBundle(cls.getName());
    }

    public final String i() {
        return this.f9362i;
    }

    public final boolean j() {
        return this.f9369p;
    }

    public final boolean k(Context context) {
        Set<String> set = this.f9366m;
        zzkb.b();
        return set.contains(zzamu.l(context));
    }

    public final String l() {
        return this.f9363j;
    }

    public final SearchAdRequest m() {
        return this.f9364k;
    }

    public final Map<Class<? extends NetworkExtras>, NetworkExtras> n() {
        return this.f9361h;
    }

    public final Bundle o() {
        return this.f9360g;
    }

    public final int p() {
        return this.f9365l;
    }

    public final Set<String> q() {
        return this.f9368o;
    }
}
