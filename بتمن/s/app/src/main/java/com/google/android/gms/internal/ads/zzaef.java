package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzaef extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaef> CREATOR = new zzaeh();

    @SafeParcelable.Field
    public final long A;

    @SafeParcelable.Field
    public final String B;

    @SafeParcelable.Field
    public final List<String> C;

    @SafeParcelable.Field
    public final String D;

    @SafeParcelable.Field
    public final zzpl E;

    @SafeParcelable.Field
    public final List<String> F;

    @SafeParcelable.Field
    public final long G;

    @SafeParcelable.Field
    public final String H;

    @SafeParcelable.Field
    public final float I;

    @SafeParcelable.Field
    public final int J;

    @SafeParcelable.Field
    public final int K;

    @SafeParcelable.Field
    public final boolean L;

    @SafeParcelable.Field
    public final boolean M;

    @SafeParcelable.Field
    public final String N;

    @SafeParcelable.Field
    public final boolean O;

    @SafeParcelable.Field
    public final String P;

    @SafeParcelable.Field
    public final boolean Q;

    @SafeParcelable.Field
    public final int R;

    @SafeParcelable.Field
    public final Bundle S;

    @SafeParcelable.Field
    public final String T;

    @SafeParcelable.Field
    public final zzlu U;

    @SafeParcelable.Field
    public final boolean V;

    @SafeParcelable.Field
    public final Bundle W;

    @SafeParcelable.Field
    public final String X;

    @SafeParcelable.Field
    public final String Y;

    @SafeParcelable.Field
    public final String Z;

    /* renamed from: a0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7577a0;

    /* renamed from: b0, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<Integer> f7578b0;

    /* renamed from: c0, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7579c0;

    /* renamed from: d0, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7580d0;

    /* renamed from: e0, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7581e0;

    /* renamed from: f0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7582f0;

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7583g;

    /* renamed from: g0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7584g0;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f7585h;

    /* renamed from: h0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7586h0;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzjj f7587i;

    /* renamed from: i0, reason: collision with root package name */
    @SafeParcelable.Field
    public final ArrayList<String> f7588i0;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzjn f7589j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7590k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final ApplicationInfo f7591l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final PackageInfo f7592m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7593n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7594o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7595p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzang f7596q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f7597r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7598s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7599t;

    /* renamed from: u, reason: collision with root package name */
    @SafeParcelable.Field
    public final Bundle f7600u;

    /* renamed from: v, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7601v;

    /* renamed from: w, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7602w;

    /* renamed from: x, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7603x;

    /* renamed from: y, reason: collision with root package name */
    @SafeParcelable.Field
    public final float f7604y;

    /* renamed from: z, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7605z;

    @SafeParcelable.Constructor
    zzaef(@SafeParcelable.Param int i8, @SafeParcelable.Param Bundle bundle, @SafeParcelable.Param zzjj zzjjVar, @SafeParcelable.Param zzjn zzjnVar, @SafeParcelable.Param String str, @SafeParcelable.Param ApplicationInfo applicationInfo, @SafeParcelable.Param PackageInfo packageInfo, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param zzang zzangVar, @SafeParcelable.Param Bundle bundle2, @SafeParcelable.Param int i9, @SafeParcelable.Param List<String> list, @SafeParcelable.Param Bundle bundle3, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i10, @SafeParcelable.Param int i11, @SafeParcelable.Param float f8, @SafeParcelable.Param String str5, @SafeParcelable.Param long j8, @SafeParcelable.Param String str6, @SafeParcelable.Param List<String> list2, @SafeParcelable.Param String str7, @SafeParcelable.Param zzpl zzplVar, @SafeParcelable.Param List<String> list3, @SafeParcelable.Param long j9, @SafeParcelable.Param String str8, @SafeParcelable.Param float f9, @SafeParcelable.Param boolean z9, @SafeParcelable.Param int i12, @SafeParcelable.Param int i13, @SafeParcelable.Param boolean z10, @SafeParcelable.Param boolean z11, @SafeParcelable.Param String str9, @SafeParcelable.Param String str10, @SafeParcelable.Param boolean z12, @SafeParcelable.Param int i14, @SafeParcelable.Param Bundle bundle4, @SafeParcelable.Param String str11, @SafeParcelable.Param zzlu zzluVar, @SafeParcelable.Param boolean z13, @SafeParcelable.Param Bundle bundle5, @SafeParcelable.Param String str12, @SafeParcelable.Param String str13, @SafeParcelable.Param String str14, @SafeParcelable.Param boolean z14, @SafeParcelable.Param List<Integer> list4, @SafeParcelable.Param String str15, @SafeParcelable.Param List<String> list5, @SafeParcelable.Param int i15, @SafeParcelable.Param boolean z15, @SafeParcelable.Param boolean z16, @SafeParcelable.Param boolean z17, @SafeParcelable.Param ArrayList<String> arrayList) {
        this.f7583g = i8;
        this.f7585h = bundle;
        this.f7587i = zzjjVar;
        this.f7589j = zzjnVar;
        this.f7590k = str;
        this.f7591l = applicationInfo;
        this.f7592m = packageInfo;
        this.f7593n = str2;
        this.f7594o = str3;
        this.f7595p = str4;
        this.f7596q = zzangVar;
        this.f7597r = bundle2;
        this.f7598s = i9;
        this.f7599t = list;
        this.F = list3 == null ? Collections.emptyList() : Collections.unmodifiableList(list3);
        this.f7600u = bundle3;
        this.f7601v = z8;
        this.f7602w = i10;
        this.f7603x = i11;
        this.f7604y = f8;
        this.f7605z = str5;
        this.A = j8;
        this.B = str6;
        this.C = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.D = str7;
        this.E = zzplVar;
        this.G = j9;
        this.H = str8;
        this.I = f9;
        this.O = z9;
        this.J = i12;
        this.K = i13;
        this.L = z10;
        this.M = z11;
        this.N = str9;
        this.P = str10;
        this.Q = z12;
        this.R = i14;
        this.S = bundle4;
        this.T = str11;
        this.U = zzluVar;
        this.V = z13;
        this.W = bundle5;
        this.X = str12;
        this.Y = str13;
        this.Z = str14;
        this.f7577a0 = z14;
        this.f7578b0 = list4;
        this.f7579c0 = str15;
        this.f7580d0 = list5;
        this.f7581e0 = i15;
        this.f7582f0 = z15;
        this.f7584g0 = z16;
        this.f7586h0 = z17;
        this.f7588i0 = arrayList;
    }

    private zzaef(Bundle bundle, zzjj zzjjVar, zzjn zzjnVar, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, String str4, zzang zzangVar, Bundle bundle2, int i8, List<String> list, List<String> list2, Bundle bundle3, boolean z8, int i9, int i10, float f8, String str5, long j8, String str6, List<String> list3, String str7, zzpl zzplVar, long j9, String str8, float f9, boolean z9, int i11, int i12, boolean z10, boolean z11, String str9, String str10, boolean z12, int i13, Bundle bundle4, String str11, zzlu zzluVar, boolean z13, Bundle bundle5, String str12, String str13, String str14, boolean z14, List<Integer> list4, String str15, List<String> list5, int i14, boolean z15, boolean z16, boolean z17, ArrayList<String> arrayList) {
        this(24, bundle, zzjjVar, zzjnVar, str, applicationInfo, packageInfo, str2, str3, str4, zzangVar, bundle2, i8, list, bundle3, z8, i9, i10, f8, str5, j8, str6, list3, str7, zzplVar, list2, j9, str8, f9, z9, i11, i12, z10, z11, str9, str10, z12, i13, bundle4, str11, zzluVar, z13, bundle5, str12, str13, str14, z14, list4, str15, list5, i14, z15, z16, z17, arrayList);
    }

    public zzaef(zzaeg zzaegVar, long j8, String str, String str2, String str3) {
        this(zzaegVar.f7606a, zzaegVar.f7607b, zzaegVar.f7608c, zzaegVar.f7609d, zzaegVar.f7610e, zzaegVar.f7611f, (String) zzano.e(zzaegVar.Q, ""), zzaegVar.f7612g, zzaegVar.f7613h, zzaegVar.f7615j, zzaegVar.f7614i, zzaegVar.f7616k, zzaegVar.f7617l, zzaegVar.f7618m, zzaegVar.f7620o, zzaegVar.f7621p, zzaegVar.f7622q, zzaegVar.f7623r, zzaegVar.f7624s, zzaegVar.f7625t, zzaegVar.f7626u, zzaegVar.f7627v, zzaegVar.f7628w, zzaegVar.f7629x, zzaegVar.f7630y, j8, zzaegVar.f7631z, zzaegVar.A, zzaegVar.B, zzaegVar.C, zzaegVar.D, zzaegVar.E, zzaegVar.F, (String) zzano.f(zzaegVar.G, "", 1L, TimeUnit.SECONDS), zzaegVar.H, zzaegVar.I, zzaegVar.J, zzaegVar.K, zzaegVar.L, zzaegVar.M, zzaegVar.N, zzaegVar.O, str, str2, str3, zzaegVar.P, zzaegVar.R, zzaegVar.S, zzaegVar.f7619n, zzaegVar.T, zzaegVar.U, zzaegVar.V, zzaegVar.W, zzaegVar.X);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f7583g);
        SafeParcelWriter.d(parcel, 2, this.f7585h, false);
        SafeParcelWriter.n(parcel, 3, this.f7587i, i8, false);
        SafeParcelWriter.n(parcel, 4, this.f7589j, i8, false);
        SafeParcelWriter.p(parcel, 5, this.f7590k, false);
        SafeParcelWriter.n(parcel, 6, this.f7591l, i8, false);
        SafeParcelWriter.n(parcel, 7, this.f7592m, i8, false);
        SafeParcelWriter.p(parcel, 8, this.f7593n, false);
        SafeParcelWriter.p(parcel, 9, this.f7594o, false);
        SafeParcelWriter.p(parcel, 10, this.f7595p, false);
        SafeParcelWriter.n(parcel, 11, this.f7596q, i8, false);
        SafeParcelWriter.d(parcel, 12, this.f7597r, false);
        SafeParcelWriter.i(parcel, 13, this.f7598s);
        SafeParcelWriter.r(parcel, 14, this.f7599t, false);
        SafeParcelWriter.d(parcel, 15, this.f7600u, false);
        SafeParcelWriter.c(parcel, 16, this.f7601v);
        SafeParcelWriter.i(parcel, 18, this.f7602w);
        SafeParcelWriter.i(parcel, 19, this.f7603x);
        SafeParcelWriter.g(parcel, 20, this.f7604y);
        SafeParcelWriter.p(parcel, 21, this.f7605z, false);
        SafeParcelWriter.l(parcel, 25, this.A);
        SafeParcelWriter.p(parcel, 26, this.B, false);
        SafeParcelWriter.r(parcel, 27, this.C, false);
        SafeParcelWriter.p(parcel, 28, this.D, false);
        SafeParcelWriter.n(parcel, 29, this.E, i8, false);
        SafeParcelWriter.r(parcel, 30, this.F, false);
        SafeParcelWriter.l(parcel, 31, this.G);
        SafeParcelWriter.p(parcel, 33, this.H, false);
        SafeParcelWriter.g(parcel, 34, this.I);
        SafeParcelWriter.i(parcel, 35, this.J);
        SafeParcelWriter.i(parcel, 36, this.K);
        SafeParcelWriter.c(parcel, 37, this.L);
        SafeParcelWriter.c(parcel, 38, this.M);
        SafeParcelWriter.p(parcel, 39, this.N, false);
        SafeParcelWriter.c(parcel, 40, this.O);
        SafeParcelWriter.p(parcel, 41, this.P, false);
        SafeParcelWriter.c(parcel, 42, this.Q);
        SafeParcelWriter.i(parcel, 43, this.R);
        SafeParcelWriter.d(parcel, 44, this.S, false);
        SafeParcelWriter.p(parcel, 45, this.T, false);
        SafeParcelWriter.n(parcel, 46, this.U, i8, false);
        SafeParcelWriter.c(parcel, 47, this.V);
        SafeParcelWriter.d(parcel, 48, this.W, false);
        SafeParcelWriter.p(parcel, 49, this.X, false);
        SafeParcelWriter.p(parcel, 50, this.Y, false);
        SafeParcelWriter.p(parcel, 51, this.Z, false);
        SafeParcelWriter.c(parcel, 52, this.f7577a0);
        SafeParcelWriter.k(parcel, 53, this.f7578b0, false);
        SafeParcelWriter.p(parcel, 54, this.f7579c0, false);
        SafeParcelWriter.r(parcel, 55, this.f7580d0, false);
        SafeParcelWriter.i(parcel, 56, this.f7581e0);
        SafeParcelWriter.c(parcel, 57, this.f7582f0);
        SafeParcelWriter.c(parcel, 58, this.f7584g0);
        SafeParcelWriter.c(parcel, 59, this.f7586h0);
        SafeParcelWriter.r(parcel, 60, this.f7588i0, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
