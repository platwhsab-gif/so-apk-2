package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzjj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjj> CREATOR = new zzjl();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9279g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f9280h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f9281i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9282j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f9283k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9284l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9285m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9286n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9287o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzmq f9288p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    public final Location f9289q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9290r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f9291s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f9292t;

    /* renamed from: u, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f9293u;

    /* renamed from: v, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9294v;

    /* renamed from: w, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9295w;

    /* renamed from: x, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9296x;

    @SafeParcelable.Constructor
    public zzjj(@SafeParcelable.Param int i8, @SafeParcelable.Param long j8, @SafeParcelable.Param Bundle bundle, @SafeParcelable.Param int i9, @SafeParcelable.Param List<String> list, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i10, @SafeParcelable.Param boolean z9, @SafeParcelable.Param String str, @SafeParcelable.Param zzmq zzmqVar, @SafeParcelable.Param Location location, @SafeParcelable.Param String str2, @SafeParcelable.Param Bundle bundle2, @SafeParcelable.Param Bundle bundle3, @SafeParcelable.Param List<String> list2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param boolean z10) {
        this.f9279g = i8;
        this.f9280h = j8;
        this.f9281i = bundle == null ? new Bundle() : bundle;
        this.f9282j = i9;
        this.f9283k = list;
        this.f9284l = z8;
        this.f9285m = i10;
        this.f9286n = z9;
        this.f9287o = str;
        this.f9288p = zzmqVar;
        this.f9289q = location;
        this.f9290r = str2;
        this.f9291s = bundle2 == null ? new Bundle() : bundle2;
        this.f9292t = bundle3;
        this.f9293u = list2;
        this.f9294v = str3;
        this.f9295w = str4;
        this.f9296x = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjj)) {
            return false;
        }
        zzjj zzjjVar = (zzjj) obj;
        return this.f9279g == zzjjVar.f9279g && this.f9280h == zzjjVar.f9280h && Objects.a(this.f9281i, zzjjVar.f9281i) && this.f9282j == zzjjVar.f9282j && Objects.a(this.f9283k, zzjjVar.f9283k) && this.f9284l == zzjjVar.f9284l && this.f9285m == zzjjVar.f9285m && this.f9286n == zzjjVar.f9286n && Objects.a(this.f9287o, zzjjVar.f9287o) && Objects.a(this.f9288p, zzjjVar.f9288p) && Objects.a(this.f9289q, zzjjVar.f9289q) && Objects.a(this.f9290r, zzjjVar.f9290r) && Objects.a(this.f9291s, zzjjVar.f9291s) && Objects.a(this.f9292t, zzjjVar.f9292t) && Objects.a(this.f9293u, zzjjVar.f9293u) && Objects.a(this.f9294v, zzjjVar.f9294v) && Objects.a(this.f9295w, zzjjVar.f9295w) && this.f9296x == zzjjVar.f9296x;
    }

    public final int hashCode() {
        return Objects.b(Integer.valueOf(this.f9279g), Long.valueOf(this.f9280h), this.f9281i, Integer.valueOf(this.f9282j), this.f9283k, Boolean.valueOf(this.f9284l), Integer.valueOf(this.f9285m), Boolean.valueOf(this.f9286n), this.f9287o, this.f9288p, this.f9289q, this.f9290r, this.f9291s, this.f9292t, this.f9293u, this.f9294v, this.f9295w, Boolean.valueOf(this.f9296x));
    }

    public final zzjj r() {
        Bundle bundle = this.f9291s.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle == null) {
            bundle = this.f9281i;
            this.f9291s.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle);
        }
        return new zzjj(this.f9279g, this.f9280h, bundle, this.f9282j, this.f9283k, this.f9284l, this.f9285m, this.f9286n, this.f9287o, this.f9288p, this.f9289q, this.f9290r, this.f9291s, this.f9292t, this.f9293u, this.f9294v, this.f9295w, this.f9296x);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f9279g);
        SafeParcelWriter.l(parcel, 2, this.f9280h);
        SafeParcelWriter.d(parcel, 3, this.f9281i, false);
        SafeParcelWriter.i(parcel, 4, this.f9282j);
        SafeParcelWriter.r(parcel, 5, this.f9283k, false);
        SafeParcelWriter.c(parcel, 6, this.f9284l);
        SafeParcelWriter.i(parcel, 7, this.f9285m);
        SafeParcelWriter.c(parcel, 8, this.f9286n);
        SafeParcelWriter.p(parcel, 9, this.f9287o, false);
        SafeParcelWriter.n(parcel, 10, this.f9288p, i8, false);
        SafeParcelWriter.n(parcel, 11, this.f9289q, i8, false);
        SafeParcelWriter.p(parcel, 12, this.f9290r, false);
        SafeParcelWriter.d(parcel, 13, this.f9291s, false);
        SafeParcelWriter.d(parcel, 14, this.f9292t, false);
        SafeParcelWriter.r(parcel, 15, this.f9293u, false);
        SafeParcelWriter.p(parcel, 16, this.f9294v, false);
        SafeParcelWriter.p(parcel, 17, this.f9295w, false);
        SafeParcelWriter.c(parcel, 18, this.f9296x);
        SafeParcelWriter.b(parcel, iA);
    }
}
