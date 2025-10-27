package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzaej extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaej> CREATOR = new zzaek();

    @SafeParcelable.Field
    public final boolean A;

    @SafeParcelable.Field
    public final boolean B;

    @SafeParcelable.Field
    public final boolean C;

    @SafeParcelable.Field
    public final boolean D;

    @SafeParcelable.Field
    private zzaev E;

    @SafeParcelable.Field
    public String F;

    @SafeParcelable.Field
    public final String G;

    @SafeParcelable.Field
    public final boolean H;

    @SafeParcelable.Field
    public final boolean I;

    @SafeParcelable.Field
    public final zzaig J;

    @SafeParcelable.Field
    public final List<String> K;

    @SafeParcelable.Field
    public final List<String> L;

    @SafeParcelable.Field
    public final boolean M;

    @SafeParcelable.Field
    public final zzael N;

    @SafeParcelable.Field
    public final boolean O;

    @SafeParcelable.Field
    public String P;

    @SafeParcelable.Field
    public final List<String> Q;

    @SafeParcelable.Field
    public final boolean R;

    @SafeParcelable.Field
    public final String S;

    @SafeParcelable.Field
    public final zzaiq T;

    @SafeParcelable.Field
    public final String U;

    @SafeParcelable.Field
    public final boolean V;

    @SafeParcelable.Field
    public final boolean W;

    @SafeParcelable.Field
    private Bundle X;

    @SafeParcelable.Field
    public final boolean Y;

    @SafeParcelable.Field
    public final int Z;

    /* renamed from: a0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7633a0;

    /* renamed from: b0, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7634b0;

    /* renamed from: c0, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7635c0;

    /* renamed from: d0, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7636d0;

    /* renamed from: g, reason: collision with root package name */
    private zzaef f7637g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f7638h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7639i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public String f7640j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7641k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7642l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7643m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f7644n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7645o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f7646p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    public final List<String> f7647q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f7648r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f7649s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7650t;

    /* renamed from: u, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f7651u;

    /* renamed from: v, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7652v;

    /* renamed from: w, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7653w;

    /* renamed from: x, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7654x;

    /* renamed from: y, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7655y;

    /* renamed from: z, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f7656z;

    public zzaej(int i8) {
        this(19, null, null, null, i8, null, -1L, false, -1L, null, -1L, -1, null, -1L, null, false, null, null, false, false, false, true, false, null, null, null, false, false, null, null, null, false, null, false, null, null, false, null, null, null, true, false, null, false, 0, false, null, false, null);
    }

    public zzaej(int i8, long j8) {
        this(19, null, null, null, i8, null, -1L, false, -1L, null, j8, -1, null, -1L, null, false, null, null, false, false, false, true, false, null, null, null, false, false, null, null, null, false, null, false, null, null, false, null, null, null, true, false, null, false, 0, false, null, false, null);
    }

    @SafeParcelable.Constructor
    zzaej(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param List<String> list, @SafeParcelable.Param int i9, @SafeParcelable.Param List<String> list2, @SafeParcelable.Param long j8, @SafeParcelable.Param boolean z8, @SafeParcelable.Param long j9, @SafeParcelable.Param List<String> list3, @SafeParcelable.Param long j10, @SafeParcelable.Param int i10, @SafeParcelable.Param String str3, @SafeParcelable.Param long j11, @SafeParcelable.Param String str4, @SafeParcelable.Param boolean z9, @SafeParcelable.Param String str5, @SafeParcelable.Param String str6, @SafeParcelable.Param boolean z10, @SafeParcelable.Param boolean z11, @SafeParcelable.Param boolean z12, @SafeParcelable.Param boolean z13, @SafeParcelable.Param boolean z14, @SafeParcelable.Param zzaev zzaevVar, @SafeParcelable.Param String str7, @SafeParcelable.Param String str8, @SafeParcelable.Param boolean z15, @SafeParcelable.Param boolean z16, @SafeParcelable.Param zzaig zzaigVar, @SafeParcelable.Param List<String> list4, @SafeParcelable.Param List<String> list5, @SafeParcelable.Param boolean z17, @SafeParcelable.Param zzael zzaelVar, @SafeParcelable.Param boolean z18, @SafeParcelable.Param String str9, @SafeParcelable.Param List<String> list6, @SafeParcelable.Param boolean z19, @SafeParcelable.Param String str10, @SafeParcelable.Param zzaiq zzaiqVar, @SafeParcelable.Param String str11, @SafeParcelable.Param boolean z20, @SafeParcelable.Param boolean z21, @SafeParcelable.Param Bundle bundle, @SafeParcelable.Param boolean z22, @SafeParcelable.Param int i11, @SafeParcelable.Param boolean z23, @SafeParcelable.Param List<String> list7, @SafeParcelable.Param boolean z24, @SafeParcelable.Param String str12) {
        zzafj zzafjVar;
        this.f7638h = i8;
        this.f7639i = str;
        this.f7640j = str2;
        this.f7641k = list != null ? Collections.unmodifiableList(list) : null;
        this.f7642l = i9;
        this.f7643m = list2 != null ? Collections.unmodifiableList(list2) : null;
        this.f7644n = j8;
        this.f7645o = z8;
        this.f7646p = j9;
        this.f7647q = list3 != null ? Collections.unmodifiableList(list3) : null;
        this.f7648r = j10;
        this.f7649s = i10;
        this.f7650t = str3;
        this.f7651u = j11;
        this.f7652v = str4;
        this.f7653w = z9;
        this.f7654x = str5;
        this.f7655y = str6;
        this.f7656z = z10;
        this.A = z11;
        this.B = z12;
        this.C = z13;
        this.V = z20;
        this.D = z14;
        this.E = zzaevVar;
        this.F = str7;
        this.G = str8;
        if (this.f7640j == null && zzaevVar != null && (zzafjVar = (zzafj) zzaevVar.r(zzafj.CREATOR)) != null && !TextUtils.isEmpty(zzafjVar.f7689g)) {
            this.f7640j = zzafjVar.f7689g;
        }
        this.H = z15;
        this.I = z16;
        this.J = zzaigVar;
        this.K = list4;
        this.L = list5;
        this.M = z17;
        this.N = zzaelVar;
        this.O = z18;
        this.P = str9;
        this.Q = list6;
        this.R = z19;
        this.S = str10;
        this.T = zzaiqVar;
        this.U = str11;
        this.W = z21;
        this.X = bundle;
        this.Y = z22;
        this.Z = i11;
        this.f7633a0 = z23;
        this.f7634b0 = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f7635c0 = z24;
        this.f7636d0 = str12;
    }

    public zzaej(zzaef zzaefVar, String str, String str2, List<String> list, List<String> list2, long j8, boolean z8, long j9, List<String> list3, long j10, int i8, String str3, long j11, String str4, String str5, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, String str6, boolean z14, boolean z15, zzaig zzaigVar, List<String> list4, List<String> list5, boolean z16, zzael zzaelVar, boolean z17, String str7, List<String> list6, boolean z18, String str8, zzaiq zzaiqVar, String str9, boolean z19, boolean z20, boolean z21, int i9, boolean z22, List<String> list7, boolean z23, String str10) {
        this(19, str, str2, list, -2, list2, j8, z8, -1L, list3, j10, i8, str3, j11, str4, false, null, str5, z9, z10, z11, z12, false, null, null, str6, z14, z15, zzaigVar, list4, list5, z16, zzaelVar, z17, str7, list6, z18, str8, zzaiqVar, str9, z19, z20, null, z21, i9, z22, list7, z23, str10);
        this.f7637g = zzaefVar;
    }

    public zzaej(zzaef zzaefVar, String str, String str2, List<String> list, List<String> list2, long j8, boolean z8, long j9, List<String> list3, long j10, int i8, String str3, long j11, String str4, boolean z9, String str5, String str6, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str7, boolean z15, boolean z16, zzaig zzaigVar, List<String> list4, List<String> list5, boolean z17, zzael zzaelVar, boolean z18, String str8, List<String> list6, boolean z19, String str9, zzaiq zzaiqVar, String str10, boolean z20, boolean z21, boolean z22, int i9, boolean z23, List<String> list7, boolean z24, String str11) {
        this(19, str, str2, list, -2, list2, j8, z8, j9, list3, j10, i8, str3, j11, str4, z9, str5, str6, z10, z11, z12, z13, z14, null, null, str7, z15, z16, zzaigVar, list4, list5, z17, zzaelVar, z18, str8, list6, z19, str9, zzaiqVar, str10, z20, z21, null, z22, 0, z23, list7, z24, str11);
        this.f7637g = zzaefVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        zzaef zzaefVar = this.f7637g;
        if (zzaefVar != null && zzaefVar.f7583g >= 9 && !TextUtils.isEmpty(this.f7640j)) {
            this.E = new zzaev(new zzafj(this.f7640j));
            this.f7640j = null;
        }
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f7638h);
        SafeParcelWriter.p(parcel, 2, this.f7639i, false);
        SafeParcelWriter.p(parcel, 3, this.f7640j, false);
        SafeParcelWriter.r(parcel, 4, this.f7641k, false);
        SafeParcelWriter.i(parcel, 5, this.f7642l);
        SafeParcelWriter.r(parcel, 6, this.f7643m, false);
        SafeParcelWriter.l(parcel, 7, this.f7644n);
        SafeParcelWriter.c(parcel, 8, this.f7645o);
        SafeParcelWriter.l(parcel, 9, this.f7646p);
        SafeParcelWriter.r(parcel, 10, this.f7647q, false);
        SafeParcelWriter.l(parcel, 11, this.f7648r);
        SafeParcelWriter.i(parcel, 12, this.f7649s);
        SafeParcelWriter.p(parcel, 13, this.f7650t, false);
        SafeParcelWriter.l(parcel, 14, this.f7651u);
        SafeParcelWriter.p(parcel, 15, this.f7652v, false);
        SafeParcelWriter.c(parcel, 18, this.f7653w);
        SafeParcelWriter.p(parcel, 19, this.f7654x, false);
        SafeParcelWriter.p(parcel, 21, this.f7655y, false);
        SafeParcelWriter.c(parcel, 22, this.f7656z);
        SafeParcelWriter.c(parcel, 23, this.A);
        SafeParcelWriter.c(parcel, 24, this.B);
        SafeParcelWriter.c(parcel, 25, this.C);
        SafeParcelWriter.c(parcel, 26, this.D);
        SafeParcelWriter.n(parcel, 28, this.E, i8, false);
        SafeParcelWriter.p(parcel, 29, this.F, false);
        SafeParcelWriter.p(parcel, 30, this.G, false);
        SafeParcelWriter.c(parcel, 31, this.H);
        SafeParcelWriter.c(parcel, 32, this.I);
        SafeParcelWriter.n(parcel, 33, this.J, i8, false);
        SafeParcelWriter.r(parcel, 34, this.K, false);
        SafeParcelWriter.r(parcel, 35, this.L, false);
        SafeParcelWriter.c(parcel, 36, this.M);
        SafeParcelWriter.n(parcel, 37, this.N, i8, false);
        SafeParcelWriter.c(parcel, 38, this.O);
        SafeParcelWriter.p(parcel, 39, this.P, false);
        SafeParcelWriter.r(parcel, 40, this.Q, false);
        SafeParcelWriter.c(parcel, 42, this.R);
        SafeParcelWriter.p(parcel, 43, this.S, false);
        SafeParcelWriter.n(parcel, 44, this.T, i8, false);
        SafeParcelWriter.p(parcel, 45, this.U, false);
        SafeParcelWriter.c(parcel, 46, this.V);
        SafeParcelWriter.c(parcel, 47, this.W);
        SafeParcelWriter.d(parcel, 48, this.X, false);
        SafeParcelWriter.c(parcel, 49, this.Y);
        SafeParcelWriter.i(parcel, 50, this.Z);
        SafeParcelWriter.c(parcel, 51, this.f7633a0);
        SafeParcelWriter.r(parcel, 52, this.f7634b0, false);
        SafeParcelWriter.c(parcel, 53, this.f7635c0);
        SafeParcelWriter.p(parcel, 54, this.f7636d0, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
