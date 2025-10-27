package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzadh;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new zzar();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5248g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5249h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5250i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5251j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final float f5252k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f5253l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5254m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5255n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5256o;

    @SafeParcelable.Constructor
    zzaq(@SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param String str, @SafeParcelable.Param boolean z10, @SafeParcelable.Param float f8, @SafeParcelable.Param int i8, @SafeParcelable.Param boolean z11, @SafeParcelable.Param boolean z12, @SafeParcelable.Param boolean z13) {
        this.f5248g = z8;
        this.f5249h = z9;
        this.f5250i = str;
        this.f5251j = z10;
        this.f5252k = f8;
        this.f5253l = i8;
        this.f5254m = z11;
        this.f5255n = z12;
        this.f5256o = z13;
    }

    public zzaq(boolean z8, boolean z9, boolean z10, float f8, int i8, boolean z11, boolean z12, boolean z13) {
        this(z8, z9, null, z10, f8, i8, z11, z12, z13);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 2, this.f5248g);
        SafeParcelWriter.c(parcel, 3, this.f5249h);
        SafeParcelWriter.p(parcel, 4, this.f5250i, false);
        SafeParcelWriter.c(parcel, 5, this.f5251j);
        SafeParcelWriter.g(parcel, 6, this.f5252k);
        SafeParcelWriter.i(parcel, 7, this.f5253l);
        SafeParcelWriter.c(parcel, 8, this.f5254m);
        SafeParcelWriter.c(parcel, 9, this.f5255n);
        SafeParcelWriter.c(parcel, 10, this.f5256o);
        SafeParcelWriter.b(parcel, iA);
    }
}
