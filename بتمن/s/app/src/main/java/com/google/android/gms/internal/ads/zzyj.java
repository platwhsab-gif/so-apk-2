package com.google.android.gms.internal.ads;

import android.location.Location;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import java.util.Date;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public final class zzyj implements MediationAdRequest {

    /* renamed from: a, reason: collision with root package name */
    private final Date f10006a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10007b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<String> f10008c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10009d;

    /* renamed from: e, reason: collision with root package name */
    private final Location f10010e;

    /* renamed from: f, reason: collision with root package name */
    private final int f10011f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10012g;

    public zzyj(Date date, int i8, Set<String> set, Location location, boolean z8, int i9, boolean z9) {
        this.f10006a = date;
        this.f10007b = i8;
        this.f10008c = set;
        this.f10010e = location;
        this.f10009d = z8;
        this.f10011f = i9;
        this.f10012g = z9;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int a() {
        return this.f10011f;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean c() {
        return this.f10012g;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Date f() {
        return this.f10006a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean g() {
        return this.f10009d;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set<String> h() {
        return this.f10008c;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location k() {
        return this.f10010e;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int m() {
        return this.f10007b;
    }
}
